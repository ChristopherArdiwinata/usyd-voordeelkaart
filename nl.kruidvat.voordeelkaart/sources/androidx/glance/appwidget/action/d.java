package androidx.glance.appwidget.action;

import android.content.Context;
import com.adyen.threeds2.R;
import d8.s;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;

/* JADX INFO: compiled from: RunCallbackAction.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rR\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/glance/appwidget/action/d;", "Le8/a;", "Ljava/lang/Class;", "Lg8/a;", "callbackClass", "Ljava/lang/Class;", "c", "()Ljava/lang/Class;", "Le8/d;", "parameters", "Le8/d;", "getParameters", "()Le8/d;", "a", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements e8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7314b = 8;

    /* JADX INFO: renamed from: androidx.glance.appwidget.action.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RunCallbackAction.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/glance/appwidget/action/d$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "className", "Ld8/s;", "glanceId", "Le8/d;", "parameters", "Ll30/j0;", "a", "(Landroid/content/Context;Ljava/lang/String;Ld8/s;Le8/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object a(Context context, String str, s sVar, e8.d dVar, Continuation<? super j0> continuation) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
            Class<?> cls = Class.forName(str);
            if (!g8.a.class.isAssignableFrom(cls)) {
                throw new IllegalStateException("Provided class must implement ActionCallback.");
            }
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            kotlin.jvm.internal.s.g(objNewInstance, "null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback");
            Object objA = ((g8.a) objNewInstance).a(context, sVar, dVar, continuation);
            return objA == q30.b.f() ? objA : j0.f45804a;
        }

        private Companion() {
        }
    }

    public final Class<? extends g8.a> c() {
        throw null;
    }

    public final e8.d getParameters() {
        throw null;
    }
}
