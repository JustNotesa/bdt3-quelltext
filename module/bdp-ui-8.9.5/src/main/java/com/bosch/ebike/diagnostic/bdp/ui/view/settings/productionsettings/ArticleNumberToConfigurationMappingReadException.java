package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings;

public class ArticleNumberToConfigurationMappingReadException extends Exception {
   private final ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus articleNumberToConfigurationMappingStatus;

   ArticleNumberToConfigurationMappingReadException(
      String message, ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus articleNumberToConfigurationMappingStatus
   ) {
      super(message);
      this.articleNumberToConfigurationMappingStatus = articleNumberToConfigurationMappingStatus;
   }

   ArticleNumberToConfigurationMappingReadException(
      String message,
      Throwable throwable,
      ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus articleNumberToConfigurationMappingStatus
   ) {
      super(message, throwable);
      this.articleNumberToConfigurationMappingStatus = articleNumberToConfigurationMappingStatus;
   }

   public ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus getArticleNumberToConfigurationMappingStatus() {
      return this.articleNumberToConfigurationMappingStatus;
   }
}
