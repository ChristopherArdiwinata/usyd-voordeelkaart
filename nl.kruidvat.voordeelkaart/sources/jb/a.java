package jb;

import android.content.Context;
import com.adyen.threeds2.R;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ApplicationContextHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljb/a;", "", "<init>", "()V", "Landroid/content/Context;", "applicationContext", "Ll30/j0;", "b", "(Landroid/content/Context;)V", "", "Z", "isInitialized", "Ljava/lang/ref/WeakReference;", "c", "Ljava/lang/ref/WeakReference;", "applicationContextReference", "a", "()Landroid/content/Context;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f41680a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static boolean isInitialized;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static WeakReference<Context> applicationContextReference;

    private a() {
    }

    public final Context a() {
        WeakReference<Context> weakReference = applicationContextReference;
        if (weakReference == null) {
            s.y("applicationContextReference");
            weakReference = null;
        }
        Context context = weakReference.get();
        s.f(context);
        return context;
    }

    public final void b(Context applicationContext) {
        s.i(applicationContext, "applicationContext");
        if (isInitialized) {
            return;
        }
        isInitialized = true;
        applicationContextReference = new WeakReference<>(applicationContext.getApplicationContext());
    }
}
