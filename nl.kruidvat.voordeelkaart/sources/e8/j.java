package e8;

import android.app.Activity;
import android.os.Bundle;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: StartActivityAction.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Le8/j;", "Le8/h;", "Ljava/lang/Class;", "Landroid/app/Activity;", "activityClass", "Le8/d;", "parameters", "Landroid/os/Bundle;", "activityOptions", "<init>", "(Ljava/lang/Class;Le8/d;Landroid/os/Bundle;)V", "a", "Ljava/lang/Class;", "c", "()Ljava/lang/Class;", "b", "Le8/d;", "getParameters", "()Le8/d;", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Class<? extends Activity> activityClass;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d parameters;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Bundle activityOptions;

    public j(Class<? extends Activity> cls, d dVar, Bundle bundle) {
        this.activityClass = cls;
        this.parameters = dVar;
        this.activityOptions = bundle;
    }

    @Override // e8.h
    /* JADX INFO: renamed from: a, reason: from getter */
    public Bundle getActivityOptions() {
        return this.activityOptions;
    }

    public final Class<? extends Activity> c() {
        return this.activityClass;
    }

    @Override // e8.h
    public d getParameters() {
        return this.parameters;
    }
}
