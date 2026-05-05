package atd.k;

import android.app.Application;
import android.media.AudioTrack;
import android.view.KeyEvent;
import com.adyen.threeds2.R;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/AppId;", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameter;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/adyen/threeds2/internal/deviceinfo/parameter/DeviceParameterResult$Success$StringValue;", "getDeviceParameterResult-GaL_DrQ", "()Ljava/lang/String;", "getDeviceParameterResult", "Landroid/app/Application;", "Companion", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class getSDKAppID extends DeviceParameter {
    private static int AuthenticationRequestParameters = 1;
    private static int BuildConfig = 1;
    private static int ChallengeResultCancelled;
    private static int getDeviceData;
    private static char[] getSDKAppID;
    private static char getSDKReferenceNumber;
    private final Application getSDKTransactionID;

    /* JADX INFO: renamed from: atd.k.getSDKAppID$getSDKAppID, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adyen/threeds2/internal/deviceinfo/parameter/common/AppId$Companion;", "", "<init>", "()V", "IDENTIFIER", "", "threeds2_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0137getSDKAppID {
        private C0137getSDKAppID() {
        }

        public /* synthetic */ C0137getSDKAppID(byte b11) {
            this();
        }
    }

    static {
        AuthenticationRequestParameters();
        KeyEvent.getDeadChar(0, 0);
        AudioTrack.getMaxVolume();
        new C0137getSDKAppID((byte) 0);
        BuildConfig = (ChallengeResultCancelled + R.styleable.AppCompatTheme_toolbarStyle) % 128;
    }

    public getSDKAppID(Application application) {
        s.i(application, "");
        this.getSDKTransactionID = application;
    }

    static void AuthenticationRequestParameters() {
        getSDKAppID = new char[]{30853, 30966, 30962, 30967};
        getSDKReferenceNumber = (char) 19806;
    }

    private String getSDKAppID() throws Throwable {
        Application application = this.getSDKTransactionID;
        atd.an.getSDKReferenceNumber sDKTransactionID = atd.an.getSDKReferenceNumber.getSDKTransactionID();
        s.h(sDKTransactionID, "");
        String strM47constructorimpl = DeviceParameterResult.Success.StringValue.m47constructorimpl(new atd.e.getDeviceData(application, sDKTransactionID).getSDKReferenceNumber());
        AuthenticationRequestParameters = (getDeviceData + 61) % 128;
        return strM47constructorimpl;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameter
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getDeviceData = (AuthenticationRequestParameters + 11) % 128;
        DeviceParameterResult.Success.StringValue stringValueM46boximpl = DeviceParameterResult.Success.StringValue.m46boximpl(getSDKAppID());
        int i11 = AuthenticationRequestParameters + 37;
        getDeviceData = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 11 / 0;
        }
        return stringValueM46boximpl;
    }
}
