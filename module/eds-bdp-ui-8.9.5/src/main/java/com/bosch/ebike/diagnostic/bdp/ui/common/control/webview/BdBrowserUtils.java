package com.bosch.ebike.diagnostic.bdp.ui.common.control.webview;

import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.io.StringWriter;
import java.util.Optional;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import netscape.javascript.JSObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.html.HTMLBodyElement;
import org.w3c.dom.html.HTMLDocument;
import org.w3c.dom.html.HTMLElement;

public class BdBrowserUtils {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdBrowserUtils.class);
   public static final BdBrowserUtils.LoggerJs LOGGER_JS = new BdBrowserUtils.LoggerJs();
   public static final String LOGGER_REF = "logger";
   public static final String BROWSER_REF = "browser";
   public static final String ADD_CODE = "function addCode(code) { let js = document.createElement('script'); js.text = code; document.body.appendChild(js); }";
   public static final String REGISTER_ONRESIZED = "window.addEventListener('resize', function(event) {"
      + insertCallback("browser", "onResized")
      + "}, true);logger.debug(\"Callback 'browser.onResized()' registered successfully\");";
   public static final String REGISTER_ONLOADED = "function delay() {  setTimeout(function() {"
      + insertCallback("browser", "onLoaded")
      + "  }, 0);}if (document.readyState == 'complete') {  delay();} else {  document.onreadystatechange = function() {    if (document.readyState === \"complete\") {      delay();    }  };}logger.debug(\"Callback 'browser.onLoaded()' registered successfully\");";
   public static final String CONTENT_BLOCK_ID = "contentBlock";
   public static final String LAYOUT_FUNCTIONS = "function getContent() { return document.getElementById('contentBlock'); }/* property = ['margin', 'padding', 'border'] *//* pos = ['top', 'right', 'bottom', 'left'] */function getInset(element, property, pos) { return parseInt(getCss(element).getPropertyValue(''.concat(property, '-', pos), 10)); }function getInsets(element, pos) { return getInset(element, 'margin', pos) + getInset(element, 'border', pos) + getInset(element, 'padding', pos); }function getHorInsets(element, property) { return getInset(element, property, 'left') + getInset(element, property, 'right'); }function getVerInsets(element, property) { return getInset(element, property, 'top') + getInset(element, property, 'bottom'); }function getMinWidth(element) { return parseInt(getCss(element).getPropertyValue('min-width')); }function getMaxWidth(element) { return parseInt(getCss(element).getPropertyValue('max-width')); }function getCss(element) { return window.getComputedStyle(element, null); }function getBody() { return document.body; }/* offset size: visible size of an element in px: padding, border and optional scrollbar included (without margin) */function getWidth(element) { return element.offsetWidth + getHorInsets(element, 'margin'); }function getHeight(element) { return element.offsetHeight + getVerInsets(element, 'margin'); }/* document relevant */function getDocWidth() { return window.innerWidth; }function getDocHeight() { return window.innerHeight; }function getFittingDocWidth() { return getWidth(getContent()) + getInsets(getBody(), 'left') + getInsets(getBody(), 'right'); }function getFittingDocHeight() { return getHeight(getContent()) + getInsets(getBody(), 'top') + getInsets(getBody(), 'bottom'); }/* scroll height: scrollable size of an element in px: padding included *//* client height: visible size of an element in px: padding included */";
   public static final String GET_DOC_WIDTH_JS = "getDocWidth();";
   public static final String GET_DOC_HEIGHT_JS = "getDocHeight();";
   public static final String GET_FITTING_DOC_WIDTH_JS = "getFittingDocWidth();";
   public static final String GET_FITTING_DOC_HEIGHT_JS = "getFittingDocHeight();";
   public static final String IS_CONTENT_WIDTH_UNCOMPRESSED_JS = "(0 < getDocWidth()) && (0 < getFittingDocWidth()) && (getDocWidth() > getFittingDocWidth());";
   public static final String IS_CONTENT_HEIGHT_UNCOMPRESSED_JS = "(0 < getDocHeight()) && (0 < getFittingDocHeight()) && (getDocHeight() > getFittingDocHeight());";
   public static final String IS_CONTENT_WIDTH_MAX_COMPRESSED_JS = "(0 == getDocWidth()) || (getDocWidth() < getFittingDocWidth());";
   public static final String IS_CONTENT_HEIGHT_MAX_COMPRESSED_JS = "(0 == getDocHeight()) || (getDocHeight() < getFittingDocHeight());";

   public static String insertCallback(String objectName, String methodName) {
      return "if (typeof "
         + objectName
         + " !== 'undefined') {  if (typeof "
         + objectName
         + "."
         + methodName
         + " === 'function') {    "
         + objectName
         + "."
         + methodName
         + "();  } else {    logger.error(\"Callback object '"
         + objectName
         + "' has no function '"
         + methodName
         + "'\");  }} else {  logger.error(\"No callback object '"
         + objectName
         + "' instance registered\");}";
   }

   private BdBrowserUtils() {
   }

   static boolean matches(@NotNull Node node, @NotNull String name, @Nullable String id) {
      return name.equalsIgnoreCase(node.getNodeName()) && (id == null || node instanceof Element element && id.equalsIgnoreCase(element.getAttribute("id")));
   }

   static Node findFirstChildMatch(@NotNull Node parent, @NotNull String name, @Nullable String id) {
      for (int idx = 0; idx < parent.getChildNodes().getLength(); idx++) {
         Node childNode = parent.getChildNodes().item(idx);
         if (matches(childNode, name, id)) {
            return childNode;
         }
      }

      return null;
   }

   static Node ensureChildExists(@NotNull HTMLDocument document, @NotNull Node parent, @NotNull String name, @Nullable String id) {
      Node node = findFirstChildMatch(parent, name, id);
      if (node != null) {
         return node;
      }

      Element element = document.createElement(name);
      if (id != null) {
         element.setAttribute("id", id);
      }

      while (parent.getChildNodes().getLength() > 0) {
         Node child = parent.getChildNodes().item(0);
         parent.removeChild(child);
         element.appendChild(child);
      }

      parent.appendChild(element);
      return element;
   }

   static Either<ErrorMessage, HTMLElement> getHtmlElement(@NotNull HTMLDocument document) {
      for (int idx = 0; idx < document.getChildNodes().getLength(); idx++) {
         if (document.getChildNodes().item(idx) instanceof HTMLElement htmlElement) {
            return Either.right(htmlElement);
         }
      }

      return Either.left(new ErrorMessage("HTML document does not contain an HTML element"));
   }

   static Either<ErrorMessage, HTMLBodyElement> getHtmlBodyElement(@NotNull HTMLElement htmlElement) {
      for (int idx = 0; idx < htmlElement.getChildNodes().getLength(); idx++) {
         if (htmlElement.getChildNodes().item(idx) instanceof HTMLBodyElement htmlBodyElement) {
            return Either.right(htmlBodyElement);
         }
      }

      return Either.left(new ErrorMessage("HTML element does not contain an HTML BODY element"));
   }

   public static Optional<ErrorMessage> addScript(BdBrowser browser, String code) {
      return browser.executeScript(
            "function addCode(code) { let js = document.createElement('script'); js.text = code; document.body.appendChild(js); }addCode(\"" + code + "\");"
         )
         .leftToOptional();
   }

   public static Optional<ErrorMessage> wrapHtmlContent(BdBrowser browser) {
      return browser.requestObjectJs("document", HTMLDocument.class)
         .andThen(
            document -> getHtmlElement(document)
               .andThen(
                  html -> getHtmlBodyElement(html)
                     .andThen(
                        body -> {
                           Element content = (Element)ensureChildExists(document, body, "DIV", "contentBlock");
                           content.setAttribute("style", "display: inline-block");
                           LOGGER.debug("HTML content has been wrapped by element <div id='{}'>", "contentBlock");
                           return browser.executeScript(
                                 "function addCode(code) { let js = document.createElement('script'); js.text = code; document.body.appendChild(js); }addCode(\"function getContent() { return document.getElementById('contentBlock'); }/* property = ['margin', 'padding', 'border'] *//* pos = ['top', 'right', 'bottom', 'left'] */function getInset(element, property, pos) { return parseInt(getCss(element).getPropertyValue(''.concat(property, '-', pos), 10)); }function getInsets(element, pos) { return getInset(element, 'margin', pos) + getInset(element, 'border', pos) + getInset(element, 'padding', pos); }function getHorInsets(element, property) { return getInset(element, property, 'left') + getInset(element, property, 'right'); }function getVerInsets(element, property) { return getInset(element, property, 'top') + getInset(element, property, 'bottom'); }function getMinWidth(element) { return parseInt(getCss(element).getPropertyValue('min-width')); }function getMaxWidth(element) { return parseInt(getCss(element).getPropertyValue('max-width')); }function getCss(element) { return window.getComputedStyle(element, null); }function getBody() { return document.body; }/* offset size: visible size of an element in px: padding, border and optional scrollbar included (without margin) */function getWidth(element) { return element.offsetWidth + getHorInsets(element, 'margin'); }function getHeight(element) { return element.offsetHeight + getVerInsets(element, 'margin'); }/* document relevant */function getDocWidth() { return window.innerWidth; }function getDocHeight() { return window.innerHeight; }function getFittingDocWidth() { return getWidth(getContent()) + getInsets(getBody(), 'left') + getInsets(getBody(), 'right'); }function getFittingDocHeight() { return getHeight(getContent()) + getInsets(getBody(), 'top') + getInsets(getBody(), 'bottom'); }/* scroll height: scrollable size of an element in px: padding included *//* client height: visible size of an element in px: padding included */\");"
                              )
                              .observeRight(ignore -> LOGGER.debug("Layout functions added as <script> tag to HTML DOM", "contentBlock"));
                        }
                     )
               )
         )
         .leftToOptional();
   }

   public static Either<ErrorMessage, Boolean> registerCallbackObject(BdBrowser browser, String objectName, Object object) {
      return browser.requestObjectJs("window", JSObject.class).mapRight(window -> {
         if ("undefined".equals(window.getMember(objectName))) {
            window.setMember(objectName, object);
            LOGGER.debug("Object '{}' registered for callbacks", objectName);
            return Boolean.TRUE;
         } else {
            return Boolean.FALSE;
         }
      });
   }

   public static Optional<ErrorMessage> registerLogger(BdBrowser browser) {
      return registerCallbackObject(browser, "logger", LOGGER_JS)
         .andThen(registered -> browser.executeScript("logger.debug(\"LoggerJs 'logger' now available...\");"))
         .leftToOptional();
   }

   public static Optional<ErrorMessage> registerOnLoadedCallback(BdBrowser browser) {
      return registerCallbackObject(browser, "browser", browser).andThen(registered -> browser.executeScript(REGISTER_ONLOADED)).leftToOptional();
   }

   public static Optional<ErrorMessage> registerOnResizedCallback(BdBrowser browser) {
      return registerCallbackObject(browser, "browser", browser).andThen(registered -> browser.executeScript(REGISTER_ONRESIZED)).leftToOptional();
   }

   static Either<ErrorMessage, String> documentToString(BdBrowser browser) {
      return browser.requestObjectJs("document", HTMLDocument.class).andThen(document -> {
         DOMSource domSource = new DOMSource(document);
         StringWriter writer = new StringWriter();
         StreamResult result = new StreamResult(writer);
         TransformerFactory tf = TransformerFactory.newInstance();

         try {
            Transformer transformer = tf.newTransformer();
            transformer.transform(domSource, result);
            return Either.right(writer.toString());
         } catch (TransformerException e) {
            return Either.left(new ErrorMessage(e.getMessage()));
         }
      });
   }

   public static class LoggerJs {
      private static final String JAVA_SCRIPT_CONSOLE = "#js.console# - {}";

      public void info(Object text) {
         BdBrowserUtils.LOGGER.info("#js.console# - {}", text);
      }

      public void warn(Object text) {
         BdBrowserUtils.LOGGER.warn("#js.console# - {}", text);
      }

      public void error(Object text) {
         BdBrowserUtils.LOGGER.error("#js.console# - {}", text);
      }

      public void debug(Object text) {
         BdBrowserUtils.LOGGER.debug("#js.console# - {}", text);
      }
   }
}
