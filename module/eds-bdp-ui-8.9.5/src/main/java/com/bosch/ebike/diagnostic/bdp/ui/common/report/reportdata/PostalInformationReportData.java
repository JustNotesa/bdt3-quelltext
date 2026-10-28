package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

import org.apache.commons.lang3.StringUtils;

public class PostalInformationReportData {
   private String header;
   private String image;
   private String name;
   private String street;
   private String postalcodeCity;
   private String phoneNumberTitle;
   private String phoneNumber;
   private String emailTitle;
   private String email;
   private String websiteTitle;
   private String website;
   private String customerNumberTitle;
   private String customerNumber;

   public String getHeader() {
      return this.replaceEmptyString(this.header);
   }

   public void setHeader(String header) {
      this.header = header;
   }

   public String getImage() {
      return this.image;
   }

   public void setImage(String image) {
      this.image = image;
   }

   public String getName() {
      return this.replaceEmptyString(this.name);
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getStreet() {
      return this.replaceEmptyString(this.street);
   }

   public void setStreet(String street) {
      this.street = street;
   }

   public String getPostalcodeCity() {
      return this.replaceEmptyString(this.postalcodeCity);
   }

   public void setPostalcodeCity(String postalcodeCity) {
      this.postalcodeCity = postalcodeCity;
   }

   public String getPhoneNumberTitle() {
      return this.replaceEmptyString(this.phoneNumberTitle);
   }

   public void setPhoneNumberTitle(String phoneNumberTitle) {
      this.phoneNumberTitle = phoneNumberTitle;
   }

   public String getPhoneNumber() {
      return this.replaceEmptyString(this.phoneNumber);
   }

   public void setPhoneNumber(String phoneNumber) {
      this.phoneNumber = phoneNumber;
   }

   public String getEmailTitle() {
      return this.replaceEmptyString(this.emailTitle);
   }

   public void setEmailTitle(String emailTitle) {
      this.emailTitle = emailTitle;
   }

   public String getEmail() {
      return this.replaceEmptyString(this.email);
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public String getWebsiteTitle() {
      return this.replaceEmptyString(this.websiteTitle);
   }

   public void setWebsiteTitle(String websiteTitle) {
      this.websiteTitle = websiteTitle;
   }

   public String getWebsite() {
      return this.replaceEmptyString(this.website);
   }

   public void setWebsite(String website) {
      this.website = website;
   }

   public String getCustomerNumberTitle() {
      return this.replaceEmptyString(this.customerNumberTitle);
   }

   public void setCustomerNumberTitle(String customerNumberTitle) {
      this.customerNumberTitle = customerNumberTitle;
   }

   public String getCustomerNumber() {
      return this.replaceEmptyString(this.customerNumber);
   }

   public void setCustomerNumber(String customerNumber) {
      this.customerNumber = customerNumber;
   }

   private String replaceEmptyString(String value) {
      return StringUtils.isNoneEmpty(value) ? value : " ";
   }

   public boolean isAvailable() {
      return !StringUtils.isEmpty(this.name);
   }
}
