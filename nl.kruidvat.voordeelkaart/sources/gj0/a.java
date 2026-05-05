package gj0;

import android.util.Log;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pj0.b;
import pj0.c;

/* JADX INFO: compiled from: AndroidLogger.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lgj0/a;", "Lpj0/c;", "Lpj0/b;", "level", "<init>", "(Lpj0/b;)V", "", "Lorg/koin/core/logger/MESSAGE;", "msg", "Ll30/j0;", "b", "(Lpj0/b;Ljava/lang/String;)V", "koin-android_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends c {

    /* JADX INFO: renamed from: gj0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidLogger.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class C0453a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32510a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f32510a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b level) {
        super(level);
        s.i(level, "level");
    }

    @Override // pj0.c
    public void b(b level, String msg) {
        s.i(level, "level");
        s.i(msg, "msg");
        int i11 = C0453a.f32510a[level.ordinal()];
        if (i11 == 1) {
            Log.d("[Koin]", msg);
            return;
        }
        if (i11 == 2) {
            Log.i("[Koin]", msg);
            return;
        }
        if (i11 == 3) {
            Log.w("[Koin]", msg);
        } else if (i11 != 4) {
            Log.e("[Koin]", msg);
        } else {
            Log.e("[Koin]", msg);
        }
    }
}
