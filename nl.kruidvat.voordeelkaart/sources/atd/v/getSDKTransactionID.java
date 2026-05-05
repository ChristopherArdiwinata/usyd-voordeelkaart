package atd.v;

import android.app.Application;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebSettings;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/webview/WebViewUserAgent;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult$Success$StringValue;", "getDeviceParameterResult-GaL_DrQ", "()Ljava/lang/String;", "getDeviceParameterResult", "Landroid/app/Application;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKTransactionID extends DeviceParameter {
    private static int AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static int ChallengeResult = 0;
    private static int ChallengeResultCancelled = 1;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static byte[] getSDKTransactionID;
    private final Application getDeviceData;

    /* JADX INFO: renamed from: atd.v.getSDKTransactionID$getSDKTransactionID, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/webview/WebViewUserAgent$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0143getSDKTransactionID {
        private C0143getSDKTransactionID() {
        }

        public /* synthetic */ C0143getSDKTransactionID(byte b11) {
            this();
        }
    }

    static {
        getSDKTransactionID();
        ViewConfiguration.getKeyRepeatTimeout();
        ViewConfiguration.getTapTimeout();
        ViewConfiguration.getLongPressTimeout();
        ViewConfiguration.getJumpTapTimeout();
        View.resolveSize(0, 0);
        new C0143getSDKTransactionID((byte) 0);
        ChallengeResult = (BuildConfig + 97) % 128;
    }

    public getSDKTransactionID(Application application) {
        s.i(application, "");
        this.getDeviceData = application;
    }

    private String AuthenticationRequestParameters() {
        int i11 = ChallengeResultCancelled + R.styleable.AppCompatTheme_windowFixedWidthMinor;
        getMessageVersion = i11 % 128;
        if (i11 % 2 != 0) {
            String defaultUserAgent = WebSettings.getDefaultUserAgent(this.getDeviceData);
            s.h(defaultUserAgent, "");
            DeviceParameterResult.Success.StringValue.m47constructorimpl(defaultUserAgent);
            throw null;
        }
        String defaultUserAgent2 = WebSettings.getDefaultUserAgent(this.getDeviceData);
        s.h(defaultUserAgent2, "");
        String strM47constructorimpl = DeviceParameterResult.Success.StringValue.m47constructorimpl(defaultUserAgent2);
        getMessageVersion = (ChallengeResultCancelled + 33) % 128;
        return strM47constructorimpl;
    }

    static void getSDKTransactionID() {
        getSDKReferenceNumber = 916809523;
        getSDKAppID = 829166691;
        AuthenticationRequestParameters = 1657723896;
        getSDKTransactionID = new byte[]{-9, -15, 3, 35};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getMessageVersion = (ChallengeResultCancelled + 91) % 128;
        DeviceParameterResult.Success.StringValue stringValueM46boximpl = DeviceParameterResult.Success.StringValue.m46boximpl(AuthenticationRequestParameters());
        ChallengeResultCancelled = (getMessageVersion + R.styleable.AppCompatTheme_toolbarStyle) % 128;
        return stringValueM46boximpl;
    }
}
