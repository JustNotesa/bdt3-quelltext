package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import java.util.List;

public class Constants {
   public static final String HEADER_LOCATION = "Location";
   public static final String AUTH_SCHEME_FALLBACK = "https";
   public static final String AUTH_HOST_FALLBACK = "p8.authz.bosch.com";
   public static final String AUTH_PATH = "auth/realms/obc/protocol/openid-connect/auth";
   public static final String TOKEN_PATH = "auth/realms/obc/protocol/openid-connect/token";
   public static final String LOGOUT_PATH = "auth/realms/obc/protocol/openid-connect/logout";
   public static final String ISSUER_PATH = "auth/realms/obc";
   public static final String CERT_PATH = "auth/realms/obc/protocol/openid-connect/certs";
   public static final String PROPERTY_CODE = "code";
   public static final String PROPERTY_QUERY = "query";
   public static final String PROPERTY_RESPONSE_TYPE = "response_type";
   public static final String PROPERTY_RESPONSE_MODE = "response_mode";
   public static final String PROPERTY_NONCE = "nonce";
   public static final String PROPERTY_STATE = "state";
   public static final String PROPERTY_SCOPE = "scope";
   public static final String SCOPE_OPEN_ID = "openid";
   public static final String PROPERTY_REDIRECT_URI = "redirect_uri";
   public static final String PROPERTY_POST_LOGOUT_REDIRECT_URI = "post_logout_redirect_uri";
   public static final String PROPERTY_CLIENT_ID = "client_id";
   public static final String PROPERTY_ID_TOKEN_HINT = "id_token_hint";
   public static final String CLIENT_ID = "bdp";
   public static final String CALLBACK_SCHEME = "http";
   public static final String CALLBACK_HOST = "localhost";
   public static final String CALLBACK_PATH_LOGIN = "callback";
   public static final String CALLBACK_PATH_LOGOUT = "callback-logout";
   public static final String FEEDBACK_PATH_LOGIN_SUCCESS = "feedback-login-success";
   public static final String FEEDBACK_PATH_ERROR = "feedback-error";
   public static final String FEEDBACK_PATH_LOGOUT_SUCCESS = "feedback-logout-success";
   public static final String FEEDBACK_FILE_ENDING = ".html";
   public static final String FEEDBACK_LOGIN_SUCCESS_FILE_NAME = "login_success";
   public static final String FEEDBACK_LOGOUT_SUCCESS_FILE_NAME = "logout_success";
   public static final String FEEDBACK_ERROR_FILE_NAME = "error";
   public static final String PARAM_ERROR_DESCRIPTION = "error_description";
   public static final String PARAM_ERROR = "error";
   public static final String REFRESH_TOKEN = "refresh_token";
   public static final String ID_TOKEN = "id_token";
   public static final String ACCESS_TOKEN = "access_token";
   public static final String PROPERTY_CODE_CHALLENGE_METHOD = "code_challenge_method";
   public static final String CODE_CHALLENGE_METHOD = "S256";
   public static final String PROPERTY_CODE_CHALLENGE = "code_challenge";
   public static final String PROPERTY_CODE_VERIFIER = "code_verifier";
   public static final String ROLES = "roles";
   public static final String REALM_ACCESS = "realm_access";
   public static final String JWT_PROPERTY_BOSCH_ID = "bosch-id";
   public static final String JWT_PROPERTY_EMAIL = "email";
   public static final String CREDENTIAL_MANAGER_TARGET = "BoschDiagnostics/tokens";
   public static final String CREDENTIAL_MANAGER_USERNAME = "token";
   public static final String CREDENTIAL_MANAGER_LICENSE_CERTIFICATE = "BoschDiagnostics/license";
   public static final String CREDENTIAL_MANAGER_LICENSE_CERTIFICATE_CHAIN = "BoschDiagnostics/licenseChain";
   public static final String HEADER_CACHE_CONTROL_NO_CACHE = "no-cache";
   public static final String HEADER_AUTHORIZATION = "Authorization";
   public static final String HEADER_BEARER = "Bearer ";
   public static final String HEADER_CACHE_CONTROL = "Cache-Control";
   public static final String HEADER_CONTENT_TYPE_WWW_FORM_URLENCODED = "application/x-www-form-urlencoded";
   public static final String HEADER_CONTENT_TYPE = "Content-Type";
   public static final String HEADER_ACCEPT_VALUE = "*/*";
   public static final String HEADER_ACCEPT_ENCODING_VALUE = "gzip, deflate, br";
   public static final String REF_VALUE = "https://ga-dev-tools.web.app";
   public static final List<Integer> PORT_POOL = List.of(8803, 8897, 47882, 48643, 49071);

   private Constants() {
   }
}
