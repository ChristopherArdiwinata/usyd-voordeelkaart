package kotlin;

import android.os.Bundle;
import com.adyen.threeds2.R;
import g40.d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.InterfaceC1887w;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.m;
import z30.a;

/* JADX INFO: renamed from: e9.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavArgsLazy.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B'\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\t\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001e\u0010\t\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0016¨\u0006\u0018"}, d2 = {"Le9/x;", "Le9/w;", "Args", "Ll30/m;", "Lg40/d;", "navArgsClass", "Lkotlin/Function0;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "argumentProducer", "<init>", "(Lg40/d;Lz30/a;)V", "", "isInitialized", "()Z", "a", "Lg40/d;", "b", "Lz30/a;", "c", "Le9/w;", "cached", "()Le9/w;", "value", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1890x<Args extends InterfaceC1887w> implements m<Args> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d<Args> navArgsClass;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a<Bundle> argumentProducer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Args cached;

    public C1890x(d<Args> navArgsClass, a<Bundle> argumentProducer) {
        s.i(navArgsClass, "navArgsClass");
        s.i(argumentProducer, "argumentProducer");
        this.navArgsClass = navArgsClass;
        this.argumentProducer = argumentProducer;
    }

    @Override // l30.m
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Args getValue() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Args args = this.cached;
        if (args != null) {
            return args;
        }
        Bundle bundleInvoke = this.argumentProducer.invoke();
        Method method = C1893y.a().get(this.navArgsClass);
        if (method == null) {
            Class clsB = y30.a.b(this.navArgsClass);
            Class<Bundle>[] clsArrB = C1893y.b();
            method = clsB.getMethod("fromBundle", (Class[]) Arrays.copyOf(clsArrB, clsArrB.length));
            C1893y.a().put(this.navArgsClass, method);
            s.h(method, "also(...)");
        }
        Object objInvoke = method.invoke(null, bundleInvoke);
        s.g(objInvoke, "null cannot be cast to non-null type Args of androidx.navigation.NavArgsLazy");
        Args args2 = (Args) objInvoke;
        this.cached = args2;
        return args2;
    }

    @Override // l30.m
    public boolean isInitialized() {
        return this.cached != null;
    }
}
