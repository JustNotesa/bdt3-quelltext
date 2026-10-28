package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.CallableDataPointMock;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.mock.bike.internal.LocallyProvidedReadableWritableSubscribableDataPointMock;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u001e\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u001e\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0006R\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0006R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u0006R\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010\u0006R\u0018\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0006R\u0018\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u0006R\u0018\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b(\u0010\u0006R\u0018\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010\u0006\u00a8\u0006+",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapperMock;",
         "",
         "bootloaderSoftwareVersion",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/mock/bike/internal/LocallyProvidedReadableWritableSubscribableDataPointMock;",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
         "getBootloaderSoftwareVersion",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/mock/bike/internal/LocallyProvidedReadableWritableSubscribableDataPointMock;",
         "executeInformationManagerCommandBosch",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/mock/bike/internal/CallableDataPointMock;",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandParameters;",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
         "getExecuteInformationManagerCommandBosch",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/mock/bike/internal/CallableDataPointMock;",
         "executeInformationManagerCommandIbd",
         "getExecuteInformationManagerCommandIbd",
         "executeInformationManagerCommandOem",
         "getExecuteInformationManagerCommandOem",
         "executeInformationManagerCommandSp",
         "getExecuteInformationManagerCommandSp",
         "hardwareSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;",
         "getHardwareSoftwareVersion",
         "hardwareVersion",
         "getHardwareVersion",
         "isSampleSoftware",
         "",
         "manufacturingDate",
         "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
         "getManufacturingDate",
         "partNumber",
         "Lcom/bosch/ebike/bes3/messagebus/PartNumber;",
         "getPartNumber",
         "productCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductCode;",
         "getProductCode",
         "productName",
         "Lcom/bosch/ebike/bes3/messagebus/ProductName;",
         "getProductName",
         "serialNumber",
         "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;",
         "getSerialNumber",
         "softwareVersion",
         "getSoftwareVersion",
         "domain-framework"
   }
)
@FlowPreview
@ExperimentalCoroutinesApi
@ExperimentalUnsignedTypes
public interface ComponentMessageBusWrapperMock {
   @NotNull
   LocallyProvidedReadableWritableSubscribableDataPointMock<ProductCode> getProductCode();

   @NotNull
   LocallyProvidedReadableWritableSubscribableDataPointMock<SoftwareVersion> getSoftwareVersion();

   @NotNull
   LocallyProvidedReadableWritableSubscribableDataPointMock<ShortVersion> getHardwareSoftwareVersion();

   @NotNull
   LocallyProvidedReadableWritableSubscribableDataPointMock<SoftwareVersion> getBootloaderSoftwareVersion();

   @NotNull
   LocallyProvidedReadableWritableSubscribableDataPointMock<ShortVersion> getHardwareVersion();

   @NotNull
   LocallyProvidedReadableWritableSubscribableDataPointMock<SerialNumber> getSerialNumber();

   @NotNull
   LocallyProvidedReadableWritableSubscribableDataPointMock<DateDDMMYYYY> getManufacturingDate();

   @NotNull
   LocallyProvidedReadableWritableSubscribableDataPointMock<ProductName> getProductName();

   @NotNull
   LocallyProvidedReadableWritableSubscribableDataPointMock<PartNumber> getPartNumber();

   @NotNull
   LocallyProvidedReadableWritableSubscribableDataPointMock<Boolean> isSampleSoftware();

   @NotNull
   CallableDataPointMock<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandBosch();

   @NotNull
   CallableDataPointMock<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandIbd();

   @NotNull
   CallableDataPointMock<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandOem();

   @NotNull
   CallableDataPointMock<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandSp();
}
