package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\bK\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004pqrsB\u00e1\u0002\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\"\u00a2\u0006\u0002\u0010&J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0017H\u00c6\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u001fH\u00c6\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010^\u001a\u0004\u0018\u00010\"H\u00c6\u0003\u00a2\u0006\u0002\u0010FJ\u000b\u0010_\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010a\u001a\u0004\u0018\u00010\"H\u00c6\u0003\u00a2\u0006\u0002\u0010FJ\u0010\u0010b\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u00108J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00ea\u0002\u0010i\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\"H\u00c6\u0001\u00a2\u0006\u0002\u0010jJ\u0013\u0010k\u001a\u00020\u00062\b\u0010l\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010m\u001a\u00020nH\u00d6\u0001J\t\u0010o\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010,R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010,R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010,R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010,R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010,R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u00109\u001a\u0004\b\u0005\u00108R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010,R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010,R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010,R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010,R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010,R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010,R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010,R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0013\u0010 \u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010,R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010,R\u0015\u0010!\u001a\u0004\u0018\u00010\"\u00a2\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR\u0013\u0010#\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010,R\u0013\u0010$\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u0010,R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u0010,R\u0015\u0010%\u001a\u0004\u0018\u00010\"\u00a2\u0006\n\n\u0002\u0010G\u001a\u0004\bK\u0010F\u00a8\u0006t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile;",
         "",
         "id",
         "",
         "ownerId",
         "isDeleted",
         "",
         "name",
         "createdDate",
         "createdById",
         "lastModifiedDate",
         "lastModifiedById",
         "systemModstamp",
         "lastViewedDate",
         "lastReferencedDate",
         "category",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Category;",
         "connector",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Connector;",
         "contentVersionId",
         "conversionJobId",
         "conversionMessage",
         "conversionStatus",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$ConversionStatus;",
         "description",
         "fileExtension",
         "fileUrlExpiration",
         "fileUrl",
         "lastUploadDatetime",
         "mimeType",
         "origin",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Origin;",
         "originalFileName",
         "propertySize",
         "",
         "sourceContentDocumentId",
         "storageReferenceId",
         "uploadTries",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Category;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Connector;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$ConversionStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Origin;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V",
         "getCategory",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Category;",
         "getConnector",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Connector;",
         "getContentVersionId",
         "()Ljava/lang/String;",
         "getConversionJobId",
         "getConversionMessage",
         "getConversionStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$ConversionStatus;",
         "getCreatedById",
         "getCreatedDate",
         "getDescription",
         "getFileExtension",
         "getFileUrl",
         "getFileUrlExpiration",
         "getId",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getLastModifiedById",
         "getLastModifiedDate",
         "getLastReferencedDate",
         "getLastUploadDatetime",
         "getLastViewedDate",
         "getMimeType",
         "getName",
         "getOrigin",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Origin;",
         "getOriginalFileName",
         "getOwnerId",
         "getPropertySize",
         "()Ljava/lang/Double;",
         "Ljava/lang/Double;",
         "getSourceContentDocumentId",
         "getStorageReferenceId",
         "getSystemModstamp",
         "getUploadTries",
         "component1",
         "component10",
         "component11",
         "component12",
         "component13",
         "component14",
         "component15",
         "component16",
         "component17",
         "component18",
         "component19",
         "component2",
         "component20",
         "component21",
         "component22",
         "component23",
         "component24",
         "component25",
         "component26",
         "component27",
         "component28",
         "component29",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Category;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Connector;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$ConversionStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Origin;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "Category",
         "Connector",
         "ConversionStatus",
         "Origin",
         "bdp-service-case-SP-client"
   }
)
public final class ExternalFile {
   @Nullable
   private final String id;
   @Nullable
   private final String ownerId;
   @Nullable
   private final Boolean isDeleted;
   @Nullable
   private final String name;
   @Nullable
   private final String createdDate;
   @Nullable
   private final String createdById;
   @Nullable
   private final String lastModifiedDate;
   @Nullable
   private final String lastModifiedById;
   @Nullable
   private final String systemModstamp;
   @Nullable
   private final String lastViewedDate;
   @Nullable
   private final String lastReferencedDate;
   @Nullable
   private final ExternalFile.Category category;
   @Nullable
   private final ExternalFile.Connector connector;
   @Nullable
   private final String contentVersionId;
   @Nullable
   private final String conversionJobId;
   @Nullable
   private final String conversionMessage;
   @Nullable
   private final ExternalFile.ConversionStatus conversionStatus;
   @Nullable
   private final String description;
   @Nullable
   private final String fileExtension;
   @Nullable
   private final String fileUrlExpiration;
   @Nullable
   private final String fileUrl;
   @Nullable
   private final String lastUploadDatetime;
   @Nullable
   private final String mimeType;
   @Nullable
   private final ExternalFile.Origin origin;
   @Nullable
   private final String originalFileName;
   @Nullable
   private final Double propertySize;
   @Nullable
   private final String sourceContentDocumentId;
   @Nullable
   private final String storageReferenceId;
   @Nullable
   private final Double uploadTries;

   public ExternalFile(
      @Json(name = "id") @Nullable String id,
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "name") @Nullable String name,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "lastViewedDate") @Nullable String lastViewedDate,
      @Json(name = "lastReferencedDate") @Nullable String lastReferencedDate,
      @Json(name = "category") @Nullable ExternalFile.Category category,
      @Json(name = "connector") @Nullable ExternalFile.Connector connector,
      @Json(name = "contentVersionId") @Nullable String contentVersionId,
      @Json(name = "conversionJobId") @Nullable String conversionJobId,
      @Json(name = "conversionMessage") @Nullable String conversionMessage,
      @Json(name = "conversionStatus") @Nullable ExternalFile.ConversionStatus conversionStatus,
      @Json(name = "description") @Nullable String description,
      @Json(name = "fileExtension") @Nullable String fileExtension,
      @Json(name = "fileUrlExpiration") @Nullable String fileUrlExpiration,
      @Json(name = "fileUrl") @Nullable String fileUrl,
      @Json(name = "lastUploadDatetime") @Nullable String lastUploadDatetime,
      @Json(name = "mimeType") @Nullable String mimeType,
      @Json(name = "origin") @Nullable ExternalFile.Origin origin,
      @Json(name = "originalFileName") @Nullable String originalFileName,
      @Json(name = "size") @Nullable Double propertySize,
      @Json(name = "sourceContentDocumentId") @Nullable String sourceContentDocumentId,
      @Json(name = "storageReferenceId") @Nullable String storageReferenceId,
      @Json(name = "uploadTries") @Nullable Double uploadTries
   ) {
      this.id = id;
      this.ownerId = ownerId;
      this.isDeleted = isDeleted;
      this.name = name;
      this.createdDate = createdDate;
      this.createdById = createdById;
      this.lastModifiedDate = lastModifiedDate;
      this.lastModifiedById = lastModifiedById;
      this.systemModstamp = systemModstamp;
      this.lastViewedDate = lastViewedDate;
      this.lastReferencedDate = lastReferencedDate;
      this.category = category;
      this.connector = connector;
      this.contentVersionId = contentVersionId;
      this.conversionJobId = conversionJobId;
      this.conversionMessage = conversionMessage;
      this.conversionStatus = conversionStatus;
      this.description = description;
      this.fileExtension = fileExtension;
      this.fileUrlExpiration = fileUrlExpiration;
      this.fileUrl = fileUrl;
      this.lastUploadDatetime = lastUploadDatetime;
      this.mimeType = mimeType;
      this.origin = origin;
      this.originalFileName = originalFileName;
      this.propertySize = propertySize;
      this.sourceContentDocumentId = sourceContentDocumentId;
      this.storageReferenceId = storageReferenceId;
      this.uploadTries = uploadTries;
   }

   public ExternalFile(
      String id,
      String ownerId,
      Boolean isDeleted,
      String name,
      String createdDate,
      String createdById,
      String lastModifiedDate,
      String lastModifiedById,
      String systemModstamp,
      String lastViewedDate,
      String lastReferencedDate,
      ExternalFile.Category category,
      ExternalFile.Connector connector,
      String contentVersionId,
      String conversionJobId,
      String conversionMessage,
      ExternalFile.ConversionStatus conversionStatus,
      String description,
      String fileExtension,
      String fileUrlExpiration,
      String fileUrl,
      String lastUploadDatetime,
      String mimeType,
      ExternalFile.Origin origin,
      String originalFileName,
      Double propertySize,
      String sourceContentDocumentId,
      String storageReferenceId,
      Double uploadTries,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         (String)((mask & 1) != 0 ? null : id),
         (String)((mask & 2) != 0 ? null : ownerId),
         (Boolean)((mask & 4) != 0 ? null : isDeleted),
         (String)((mask & 8) != 0 ? null : name),
         (String)((mask & 16) != 0 ? null : createdDate),
         (String)((mask & 32) != 0 ? null : createdById),
         (String)((mask & 64) != 0 ? null : lastModifiedDate),
         (String)((mask & 128) != 0 ? null : lastModifiedById),
         (String)((mask & 256) != 0 ? null : systemModstamp),
         (String)((mask & 512) != 0 ? null : lastViewedDate),
         (String)((mask & 1024) != 0 ? null : lastReferencedDate),
         (ExternalFile.Category)((mask & 2048) != 0 ? null : category),
         (ExternalFile.Connector)((mask & 4096) != 0 ? null : connector),
         (String)((mask & 8192) != 0 ? null : contentVersionId),
         (String)((mask & 16384) != 0 ? null : conversionJobId),
         (String)((mask & 32768) != 0 ? null : conversionMessage),
         (ExternalFile.ConversionStatus)((mask & 65536) != 0 ? null : conversionStatus),
         (String)((mask & 131072) != 0 ? null : description),
         (String)((mask & 262144) != 0 ? null : fileExtension),
         (String)((mask & 524288) != 0 ? null : fileUrlExpiration),
         (String)((mask & 1048576) != 0 ? null : fileUrl),
         (String)((mask & 2097152) != 0 ? null : lastUploadDatetime),
         (String)((mask & 4194304) != 0 ? null : mimeType),
         (ExternalFile.Origin)((mask & 8388608) != 0 ? null : origin),
         (String)((mask & 16777216) != 0 ? null : originalFileName),
         (Double)((mask & 33554432) != 0 ? null : propertySize),
         (String)((mask & 67108864) != 0 ? null : sourceContentDocumentId),
         (String)((mask & 134217728) != 0 ? null : storageReferenceId),
         (Double)((mask & 268435456) != 0 ? null : uploadTries)
      );
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final String getOwnerId() {
      return this.ownerId;
   }

   @Nullable
   public final Boolean isDeleted() {
      return this.isDeleted;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getCreatedDate() {
      return this.createdDate;
   }

   @Nullable
   public final String getCreatedById() {
      return this.createdById;
   }

   @Nullable
   public final String getLastModifiedDate() {
      return this.lastModifiedDate;
   }

   @Nullable
   public final String getLastModifiedById() {
      return this.lastModifiedById;
   }

   @Nullable
   public final String getSystemModstamp() {
      return this.systemModstamp;
   }

   @Nullable
   public final String getLastViewedDate() {
      return this.lastViewedDate;
   }

   @Nullable
   public final String getLastReferencedDate() {
      return this.lastReferencedDate;
   }

   @Nullable
   public final ExternalFile.Category getCategory() {
      return this.category;
   }

   @Nullable
   public final ExternalFile.Connector getConnector() {
      return this.connector;
   }

   @Nullable
   public final String getContentVersionId() {
      return this.contentVersionId;
   }

   @Nullable
   public final String getConversionJobId() {
      return this.conversionJobId;
   }

   @Nullable
   public final String getConversionMessage() {
      return this.conversionMessage;
   }

   @Nullable
   public final ExternalFile.ConversionStatus getConversionStatus() {
      return this.conversionStatus;
   }

   @Nullable
   public final String getDescription() {
      return this.description;
   }

   @Nullable
   public final String getFileExtension() {
      return this.fileExtension;
   }

   @Nullable
   public final String getFileUrlExpiration() {
      return this.fileUrlExpiration;
   }

   @Nullable
   public final String getFileUrl() {
      return this.fileUrl;
   }

   @Nullable
   public final String getLastUploadDatetime() {
      return this.lastUploadDatetime;
   }

   @Nullable
   public final String getMimeType() {
      return this.mimeType;
   }

   @Nullable
   public final ExternalFile.Origin getOrigin() {
      return this.origin;
   }

   @Nullable
   public final String getOriginalFileName() {
      return this.originalFileName;
   }

   @Nullable
   public final Double getPropertySize() {
      return this.propertySize;
   }

   @Nullable
   public final String getSourceContentDocumentId() {
      return this.sourceContentDocumentId;
   }

   @Nullable
   public final String getStorageReferenceId() {
      return this.storageReferenceId;
   }

   @Nullable
   public final Double getUploadTries() {
      return this.uploadTries;
   }

   @Nullable
   public final String component1() {
      return this.id;
   }

   @Nullable
   public final String component2() {
      return this.ownerId;
   }

   @Nullable
   public final Boolean component3() {
      return this.isDeleted;
   }

   @Nullable
   public final String component4() {
      return this.name;
   }

   @Nullable
   public final String component5() {
      return this.createdDate;
   }

   @Nullable
   public final String component6() {
      return this.createdById;
   }

   @Nullable
   public final String component7() {
      return this.lastModifiedDate;
   }

   @Nullable
   public final String component8() {
      return this.lastModifiedById;
   }

   @Nullable
   public final String component9() {
      return this.systemModstamp;
   }

   @Nullable
   public final String component10() {
      return this.lastViewedDate;
   }

   @Nullable
   public final String component11() {
      return this.lastReferencedDate;
   }

   @Nullable
   public final ExternalFile.Category component12() {
      return this.category;
   }

   @Nullable
   public final ExternalFile.Connector component13() {
      return this.connector;
   }

   @Nullable
   public final String component14() {
      return this.contentVersionId;
   }

   @Nullable
   public final String component15() {
      return this.conversionJobId;
   }

   @Nullable
   public final String component16() {
      return this.conversionMessage;
   }

   @Nullable
   public final ExternalFile.ConversionStatus component17() {
      return this.conversionStatus;
   }

   @Nullable
   public final String component18() {
      return this.description;
   }

   @Nullable
   public final String component19() {
      return this.fileExtension;
   }

   @Nullable
   public final String component20() {
      return this.fileUrlExpiration;
   }

   @Nullable
   public final String component21() {
      return this.fileUrl;
   }

   @Nullable
   public final String component22() {
      return this.lastUploadDatetime;
   }

   @Nullable
   public final String component23() {
      return this.mimeType;
   }

   @Nullable
   public final ExternalFile.Origin component24() {
      return this.origin;
   }

   @Nullable
   public final String component25() {
      return this.originalFileName;
   }

   @Nullable
   public final Double component26() {
      return this.propertySize;
   }

   @Nullable
   public final String component27() {
      return this.sourceContentDocumentId;
   }

   @Nullable
   public final String component28() {
      return this.storageReferenceId;
   }

   @Nullable
   public final Double component29() {
      return this.uploadTries;
   }

   @NotNull
   public final ExternalFile copy(
      @Json(name = "id") @Nullable String id,
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "name") @Nullable String name,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "lastViewedDate") @Nullable String lastViewedDate,
      @Json(name = "lastReferencedDate") @Nullable String lastReferencedDate,
      @Json(name = "category") @Nullable ExternalFile.Category category,
      @Json(name = "connector") @Nullable ExternalFile.Connector connector,
      @Json(name = "contentVersionId") @Nullable String contentVersionId,
      @Json(name = "conversionJobId") @Nullable String conversionJobId,
      @Json(name = "conversionMessage") @Nullable String conversionMessage,
      @Json(name = "conversionStatus") @Nullable ExternalFile.ConversionStatus conversionStatus,
      @Json(name = "description") @Nullable String description,
      @Json(name = "fileExtension") @Nullable String fileExtension,
      @Json(name = "fileUrlExpiration") @Nullable String fileUrlExpiration,
      @Json(name = "fileUrl") @Nullable String fileUrl,
      @Json(name = "lastUploadDatetime") @Nullable String lastUploadDatetime,
      @Json(name = "mimeType") @Nullable String mimeType,
      @Json(name = "origin") @Nullable ExternalFile.Origin origin,
      @Json(name = "originalFileName") @Nullable String originalFileName,
      @Json(name = "size") @Nullable Double propertySize,
      @Json(name = "sourceContentDocumentId") @Nullable String sourceContentDocumentId,
      @Json(name = "storageReferenceId") @Nullable String storageReferenceId,
      @Json(name = "uploadTries") @Nullable Double uploadTries
   ) {
      return new ExternalFile(
         id,
         ownerId,
         isDeleted,
         name,
         createdDate,
         createdById,
         lastModifiedDate,
         lastModifiedById,
         systemModstamp,
         lastViewedDate,
         lastReferencedDate,
         category,
         connector,
         contentVersionId,
         conversionJobId,
         conversionMessage,
         conversionStatus,
         description,
         fileExtension,
         fileUrlExpiration,
         fileUrl,
         lastUploadDatetime,
         mimeType,
         origin,
         originalFileName,
         propertySize,
         sourceContentDocumentId,
         storageReferenceId,
         uploadTries
      );
   }

   public static ExternalFile copy$default(
      ExternalFile self,
      String id,
      String ownerId,
      Boolean isDeleted,
      String name,
      String createdDate,
      String createdById,
      String lastModifiedDate,
      String lastModifiedById,
      String systemModstamp,
      String lastViewedDate,
      String lastReferencedDate,
      ExternalFile.Category category,
      ExternalFile.Connector connector,
      String contentVersionId,
      String conversionJobId,
      String conversionMessage,
      ExternalFile.ConversionStatus conversionStatus,
      String description,
      String fileExtension,
      String fileUrlExpiration,
      String fileUrl,
      String lastUploadDatetime,
      String mimeType,
      ExternalFile.Origin origin,
      String originalFileName,
      Double propertySize,
      String sourceContentDocumentId,
      String storageReferenceId,
      Double uploadTries,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         id = self.id;
      }

      if ((mask & 2) != 0) {
         ownerId = self.ownerId;
      }

      if ((mask & 4) != 0) {
         isDeleted = self.isDeleted;
      }

      if ((mask & 8) != 0) {
         name = self.name;
      }

      if ((mask & 16) != 0) {
         createdDate = self.createdDate;
      }

      if ((mask & 32) != 0) {
         createdById = self.createdById;
      }

      if ((mask & 64) != 0) {
         lastModifiedDate = self.lastModifiedDate;
      }

      if ((mask & 128) != 0) {
         lastModifiedById = self.lastModifiedById;
      }

      if ((mask & 256) != 0) {
         systemModstamp = self.systemModstamp;
      }

      if ((mask & 512) != 0) {
         lastViewedDate = self.lastViewedDate;
      }

      if ((mask & 1024) != 0) {
         lastReferencedDate = self.lastReferencedDate;
      }

      if ((mask & 2048) != 0) {
         category = self.category;
      }

      if ((mask & 4096) != 0) {
         connector = self.connector;
      }

      if ((mask & 8192) != 0) {
         contentVersionId = self.contentVersionId;
      }

      if ((mask & 16384) != 0) {
         conversionJobId = self.conversionJobId;
      }

      if ((mask & 32768) != 0) {
         conversionMessage = self.conversionMessage;
      }

      if ((mask & 65536) != 0) {
         conversionStatus = self.conversionStatus;
      }

      if ((mask & 131072) != 0) {
         description = self.description;
      }

      if ((mask & 262144) != 0) {
         fileExtension = self.fileExtension;
      }

      if ((mask & 524288) != 0) {
         fileUrlExpiration = self.fileUrlExpiration;
      }

      if ((mask & 1048576) != 0) {
         fileUrl = self.fileUrl;
      }

      if ((mask & 2097152) != 0) {
         lastUploadDatetime = self.lastUploadDatetime;
      }

      if ((mask & 4194304) != 0) {
         mimeType = self.mimeType;
      }

      if ((mask & 8388608) != 0) {
         origin = self.origin;
      }

      if ((mask & 16777216) != 0) {
         originalFileName = self.originalFileName;
      }

      if ((mask & 33554432) != 0) {
         propertySize = self.propertySize;
      }

      if ((mask & 67108864) != 0) {
         sourceContentDocumentId = self.sourceContentDocumentId;
      }

      if ((mask & 134217728) != 0) {
         storageReferenceId = self.storageReferenceId;
      }

      if ((mask & 268435456) != 0) {
         uploadTries = self.uploadTries;
      }

      return self.copy(
         id,
         ownerId,
         isDeleted,
         name,
         createdDate,
         createdById,
         lastModifiedDate,
         lastModifiedById,
         systemModstamp,
         lastViewedDate,
         lastReferencedDate,
         category,
         connector,
         contentVersionId,
         conversionJobId,
         conversionMessage,
         conversionStatus,
         description,
         fileExtension,
         fileUrlExpiration,
         fileUrl,
         lastUploadDatetime,
         mimeType,
         origin,
         originalFileName,
         propertySize,
         sourceContentDocumentId,
         storageReferenceId,
         uploadTries
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "ExternalFile(id="
         + this.id
         + ", ownerId="
         + this.ownerId
         + ", isDeleted="
         + this.isDeleted
         + ", name="
         + this.name
         + ", createdDate="
         + this.createdDate
         + ", createdById="
         + this.createdById
         + ", lastModifiedDate="
         + this.lastModifiedDate
         + ", lastModifiedById="
         + this.lastModifiedById
         + ", systemModstamp="
         + this.systemModstamp
         + ", lastViewedDate="
         + this.lastViewedDate
         + ", lastReferencedDate="
         + this.lastReferencedDate
         + ", category="
         + this.category
         + ", connector="
         + this.connector
         + ", contentVersionId="
         + this.contentVersionId
         + ", conversionJobId="
         + this.conversionJobId
         + ", conversionMessage="
         + this.conversionMessage
         + ", conversionStatus="
         + this.conversionStatus
         + ", description="
         + this.description
         + ", fileExtension="
         + this.fileExtension
         + ", fileUrlExpiration="
         + this.fileUrlExpiration
         + ", fileUrl="
         + this.fileUrl
         + ", lastUploadDatetime="
         + this.lastUploadDatetime
         + ", mimeType="
         + this.mimeType
         + ", origin="
         + this.origin
         + ", originalFileName="
         + this.originalFileName
         + ", propertySize="
         + this.propertySize
         + ", sourceContentDocumentId="
         + this.sourceContentDocumentId
         + ", storageReferenceId="
         + this.storageReferenceId
         + ", uploadTries="
         + this.uploadTries
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id == null ? 0 : this.id.hashCode();
      result = result * 31 + (this.ownerId == null ? 0 : this.ownerId.hashCode());
      result = result * 31 + (this.isDeleted == null ? 0 : this.isDeleted.hashCode());
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      result = result * 31 + (this.createdDate == null ? 0 : this.createdDate.hashCode());
      result = result * 31 + (this.createdById == null ? 0 : this.createdById.hashCode());
      result = result * 31 + (this.lastModifiedDate == null ? 0 : this.lastModifiedDate.hashCode());
      result = result * 31 + (this.lastModifiedById == null ? 0 : this.lastModifiedById.hashCode());
      result = result * 31 + (this.systemModstamp == null ? 0 : this.systemModstamp.hashCode());
      result = result * 31 + (this.lastViewedDate == null ? 0 : this.lastViewedDate.hashCode());
      result = result * 31 + (this.lastReferencedDate == null ? 0 : this.lastReferencedDate.hashCode());
      result = result * 31 + (this.category == null ? 0 : this.category.hashCode());
      result = result * 31 + (this.connector == null ? 0 : this.connector.hashCode());
      result = result * 31 + (this.contentVersionId == null ? 0 : this.contentVersionId.hashCode());
      result = result * 31 + (this.conversionJobId == null ? 0 : this.conversionJobId.hashCode());
      result = result * 31 + (this.conversionMessage == null ? 0 : this.conversionMessage.hashCode());
      result = result * 31 + (this.conversionStatus == null ? 0 : this.conversionStatus.hashCode());
      result = result * 31 + (this.description == null ? 0 : this.description.hashCode());
      result = result * 31 + (this.fileExtension == null ? 0 : this.fileExtension.hashCode());
      result = result * 31 + (this.fileUrlExpiration == null ? 0 : this.fileUrlExpiration.hashCode());
      result = result * 31 + (this.fileUrl == null ? 0 : this.fileUrl.hashCode());
      result = result * 31 + (this.lastUploadDatetime == null ? 0 : this.lastUploadDatetime.hashCode());
      result = result * 31 + (this.mimeType == null ? 0 : this.mimeType.hashCode());
      result = result * 31 + (this.origin == null ? 0 : this.origin.hashCode());
      result = result * 31 + (this.originalFileName == null ? 0 : this.originalFileName.hashCode());
      result = result * 31 + (this.propertySize == null ? 0 : this.propertySize.hashCode());
      result = result * 31 + (this.sourceContentDocumentId == null ? 0 : this.sourceContentDocumentId.hashCode());
      result = result * 31 + (this.storageReferenceId == null ? 0 : this.storageReferenceId.hashCode());
      return result * 31 + (this.uploadTries == null ? 0 : this.uploadTries.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ExternalFile otherExternalFile)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherExternalFile.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ownerId, otherExternalFile.ownerId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isDeleted, otherExternalFile.isDeleted)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherExternalFile.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdDate, otherExternalFile.createdDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdById, otherExternalFile.createdById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModifiedDate, otherExternalFile.lastModifiedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModifiedById, otherExternalFile.lastModifiedById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.systemModstamp, otherExternalFile.systemModstamp)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastViewedDate, otherExternalFile.lastViewedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastReferencedDate, otherExternalFile.lastReferencedDate)) {
         return false;
      } else if (this.category != otherExternalFile.category) {
         return false;
      } else if (this.connector != otherExternalFile.connector) {
         return false;
      } else if (!Intrinsics.areEqual(this.contentVersionId, otherExternalFile.contentVersionId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.conversionJobId, otherExternalFile.conversionJobId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.conversionMessage, otherExternalFile.conversionMessage)) {
         return false;
      } else if (this.conversionStatus != otherExternalFile.conversionStatus) {
         return false;
      } else if (!Intrinsics.areEqual(this.description, otherExternalFile.description)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileExtension, otherExternalFile.fileExtension)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileUrlExpiration, otherExternalFile.fileUrlExpiration)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileUrl, otherExternalFile.fileUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastUploadDatetime, otherExternalFile.lastUploadDatetime)) {
         return false;
      } else if (!Intrinsics.areEqual(this.mimeType, otherExternalFile.mimeType)) {
         return false;
      } else if (this.origin != otherExternalFile.origin) {
         return false;
      } else if (!Intrinsics.areEqual(this.originalFileName, otherExternalFile.originalFileName)) {
         return false;
      } else if (!Intrinsics.areEqual((Object)this.propertySize, (Object)otherExternalFile.propertySize)) {
         return false;
      } else if (!Intrinsics.areEqual(this.sourceContentDocumentId, otherExternalFile.sourceContentDocumentId)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.storageReferenceId, otherExternalFile.storageReferenceId)
            ? false
            : Intrinsics.areEqual((Object)this.uploadTries, (Object)otherExternalFile.uploadTries);
      }
   }

   public ExternalFile() {
      this(
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         536870911,
         null
      );
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Category;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "bugReport",
            "diagnosticReport",
            "invoiceDocument",
            "letter",
            "other",
            "pictureReference",
            "registrationDocument",
            "serviceForms",
            "shippingDocument",
            "unclassified",
            "bdp-service-case-SP-client"
      }
   )
   public enum Category {
      @Json(name = "BugReport")
      bugReport("BugReport"),
      @Json(name = "DiagnosticReport")
      diagnosticReport("DiagnosticReport"),
      @Json(name = "InvoiceDocument")
      invoiceDocument("InvoiceDocument"),
      @Json(name = "Letter")
      letter("Letter"),
      @Json(name = "Other")
      other("Other"),
      @Json(name = "PictureReference")
      pictureReference("PictureReference"),
      @Json(name = "RegistrationDocument")
      registrationDocument("RegistrationDocument"),
      @Json(name = "ServiceForms")
      serviceForms("ServiceForms"),
      @Json(name = "ShippingDocument")
      shippingDocument("ShippingDocument"),
      @Json(name = "Unclassified")
      unclassified("Unclassified");

      @NotNull
      private final String value;
      private static final ExternalFile.Category[] $VALUES = $values();

      Category(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final ExternalFile.Category[] $values() {
         return new ExternalFile.Category[]{
            bugReport, diagnosticReport, invoiceDocument, letter, other, pictureReference, registrationDocument, serviceForms, shippingDocument, unclassified
         };
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Connector;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "aWS",
            "bdp-service-case-SP-client"
      }
   )
   public enum Connector {
      @Json(name = "AWS")
      aWS("AWS");

      @NotNull
      private final String value;
      private static final ExternalFile.Connector[] $VALUES = $values();

      Connector(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final ExternalFile.Connector[] $values() {
         return new ExternalFile.Connector[]{aWS};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$ConversionStatus;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "queued",
            "error",
            "converted",
            "bdp-service-case-SP-client"
      }
   )
   public enum ConversionStatus {
      @Json(name = "Queued")
      queued("Queued"),
      @Json(name = "Error")
      error("Error"),
      @Json(name = "Converted")
      converted("Converted");

      @NotNull
      private final String value;
      private static final ExternalFile.ConversionStatus[] $VALUES = $values();

      ConversionStatus(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final ExternalFile.ConversionStatus[] $values() {
         return new ExternalFile.ConversionStatus[]{queued, error, converted};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFile$Origin;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "emailAttachment",
            "bdpTool",
            "pcTool",
            "agentUpload",
            "formHandler",
            "bdp-service-case-SP-client"
      }
   )
   public enum Origin {
      @Json(name = "EmailAttachment")
      emailAttachment("EmailAttachment"),
      @Json(name = "BdpTool")
      bdpTool("BdpTool"),
      @Json(name = "PcTool")
      pcTool("PcTool"),
      @Json(name = "AgentUpload")
      agentUpload("AgentUpload"),
      @Json(name = "FormHandler")
      formHandler("FormHandler");

      @NotNull
      private final String value;
      private static final ExternalFile.Origin[] $VALUES = $values();

      Origin(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final ExternalFile.Origin[] $values() {
         return new ExternalFile.Origin[]{emailAttachment, bdpTool, pcTool, agentUpload, formHandler};
      }
   }
}
