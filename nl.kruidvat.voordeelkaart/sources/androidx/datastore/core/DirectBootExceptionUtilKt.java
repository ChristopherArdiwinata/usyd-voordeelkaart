package androidx.datastore.core;

import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DirectBootExceptionUtil.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\"\u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002H\u0007\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0000\u001a\b\u0010\n\u001a\u00020\u000bH\u0002\"\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"wrapExceptionIfDueToDirectBoot", "Ljava/lang/Exception;", "Lkotlin/Exception;", "parentDirPath", "", "exception", "isDeviceUnlocked", "", "", "TAG", "primaryUserId", "", "datastore-core"}, k = 2, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class DirectBootExceptionUtilKt {
    private static final String TAG = "DirectBootExceptionUtil";

    public static final boolean isDeviceUnlocked(Throwable th2) {
        s.i(th2, "<this>");
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            s.h(method, "getMethod(...)");
            Object objInvoke = method.invoke(null, "sys.user." + primaryUserId() + ".ce_available", "false");
            s.g(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return s.e((String) objInvoke, "true");
        } catch (Throwable th3) {
            l30.g.a(th2, th3);
            return false;
        }
    }

    private static final int primaryUserId() {
        try {
            Parcel parcelObtain = Parcel.obtain();
            s.h(parcelObtain, "obtain(...)");
            Process.myUserHandle().writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            return parcelObtain.readInt();
        } catch (Throwable unused) {
            Log.d(TAG, "Error when reading current user id. Selected default user id `0`.");
            return 0;
        }
    }

    public static final Exception wrapExceptionIfDueToDirectBoot(String str, Exception exception) {
        s.i(exception, "exception");
        if (isDeviceUnlocked(exception) || str == null) {
            return exception;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return exception;
        } catch (IOException unused) {
            return new DirectBootUsageException(exception);
        } finally {
            file.delete();
        }
    }
}
