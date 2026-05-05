package atd.q;

import android.app.Application;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/packagemanager/GetSystemAvailableFeatures;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult$Success$IntValue;", "getDeviceParameterResult--tjUSDw", "()I", "getDeviceParameterResult", "Landroid/app/Application;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKTransactionID extends DeviceParameter {
    private static int BuildConfig = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;
    private final Application AuthenticationRequestParameters;

    /* JADX INFO: renamed from: atd.q.getSDKTransactionID$getSDKTransactionID, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/packagemanager/GetSystemAvailableFeatures$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0142getSDKTransactionID {
        public static int AuthenticationRequestParameters;
        public static int getDeviceData;

        private C0142getSDKTransactionID() {
        }

        public static int getDeviceData() {
            int i11 = getDeviceData;
            int i12 = i11 % 7701263;
            getDeviceData = i11 + 1;
            if (i12 != 0) {
                return AuthenticationRequestParameters;
            }
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            AuthenticationRequestParameters = iElapsedRealtime;
            return iElapsedRealtime;
        }

        public /* synthetic */ C0142getSDKTransactionID(byte b11) {
            this();
        }
    }

    static {
        AuthenticationRequestParameters();
        View.MeasureSpec.getSize(0);
        ExpandableListView.getPackedPositionChild(0L);
        ViewConfiguration.getTapTimeout();
        new C0142getSDKTransactionID((byte) 0);
        int i11 = getSDKAppID + 29;
        BuildConfig = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    public getSDKTransactionID(Application application) {
        s.i(application, "");
        this.AuthenticationRequestParameters = application;
    }

    static void AuthenticationRequestParameters() {
        getDeviceData = 711855196;
    }

    private int getSDKTransactionID() {
        getSDKReferenceNumber = (getSDKTransactionID + 107) % 128;
        int iM33constructorimpl = DeviceParameterResult.Success.IntValue.m33constructorimpl(this.AuthenticationRequestParameters.getPackageManager().getSystemAvailableFeatures().length);
        getSDKReferenceNumber = (getSDKTransactionID + 111) % 128;
        return iM33constructorimpl;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        int i11 = getSDKReferenceNumber + 51;
        getSDKTransactionID = i11 % 128;
        if (i11 % 2 != 0) {
            DeviceParameterResult.Success.IntValue.m32boximpl(getSDKTransactionID());
            throw null;
        }
        DeviceParameterResult.Success.IntValue intValueM32boximpl = DeviceParameterResult.Success.IntValue.m32boximpl(getSDKTransactionID());
        int i12 = getSDKReferenceNumber + R.styleable.AppCompatTheme_toolbarStyle;
        getSDKTransactionID = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 97 / 0;
        }
        return intValueM32boximpl;
    }
}
