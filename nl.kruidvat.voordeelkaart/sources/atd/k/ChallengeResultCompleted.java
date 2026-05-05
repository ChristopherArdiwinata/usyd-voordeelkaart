package atd.k;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult;", "", "Success", "Failure", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult$Failure$EmptyOrNull;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult$Failure$MissingPermissions;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult$Success;", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface ChallengeResultCompleted {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult$Success;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult;", "field", "", "<init>", "(D)V", "getField", "()D", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getDeviceData implements ChallengeResultCompleted {
        private static int AuthenticationRequestParameters = 1;
        private static int getDeviceData;
        private final double getSDKReferenceNumber;

        public getDeviceData(double d11) {
            this.getSDKReferenceNumber = d11;
        }

        public final double getSDKReferenceNumber() {
            int i11 = AuthenticationRequestParameters;
            int i12 = i11 & R.styleable.AppCompatTheme_windowMinWidthMinor;
            int i13 = (~i12) & (i11 | R.styleable.AppCompatTheme_windowMinWidthMinor);
            int i14 = i12 << 1;
            int i15 = (i13 & i14) + (i14 | i13);
            getDeviceData = i15 % 128;
            int i16 = i15 % 2;
            double d11 = this.getSDKReferenceNumber;
            if (i16 != 0) {
                int i17 = 33 / 0;
            }
            getDeviceData = (i11 + 89) % 128;
            return d11;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult$Failure;", "", "<init>", "()V", "EmptyOrNull", "MissingPermissions", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class getSDKReferenceNumber {
        private static int getDeviceData = 0;
        private static int getSDKTransactionID = 1;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult$Failure$EmptyOrNull;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult;", "<init>", "()V", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class getDeviceData implements ChallengeResultCompleted {
            public static final getDeviceData AuthenticationRequestParameters = new getDeviceData();
            private static int getDeviceData = 0;
            private static int getSDKReferenceNumber = 1;

            static {
                int i11 = getSDKReferenceNumber;
                int i12 = i11 ^ 33;
                int i13 = ((i11 & 33) | i12) << 1;
                int i14 = -i12;
                int i15 = ((i13 | i14) << 1) - (i13 ^ i14);
                getDeviceData = i15 % 128;
                if (i15 % 2 != 0) {
                    throw null;
                }
            }

            private getDeviceData() {
            }
        }

        /* JADX INFO: renamed from: atd.k.ChallengeResultCompleted$getSDKReferenceNumber$getSDKReferenceNumber, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult$Failure$MissingPermissions;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/LocationResult;", "<init>", "()V", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0136getSDKReferenceNumber implements ChallengeResultCompleted {
            private static int AuthenticationRequestParameters = 1;
            private static int getDeviceData;
            public static final C0136getSDKReferenceNumber getSDKAppID = new C0136getSDKReferenceNumber();

            static {
                int i11 = getDeviceData;
                int i12 = i11 & 45;
                int i13 = ((i11 ^ 45) | i12) << 1;
                int i14 = -((i11 | 45) & (~i12));
                AuthenticationRequestParameters = ((i13 & i14) + (i14 | i13)) % 128;
            }

            private C0136getSDKReferenceNumber() {
            }
        }

        static {
            new getSDKReferenceNumber();
            int i11 = getSDKTransactionID + 9;
            getDeviceData = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
        }

        private getSDKReferenceNumber() {
        }
    }
}
