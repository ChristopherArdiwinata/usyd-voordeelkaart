package kotlin;

import com.adyen.threeds2.R;
import g40.d;
import kotlin.C1886v1;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import x60.r;
import z30.l;

/* JADX INFO: renamed from: e9.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavOptionsBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001f\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR*\u0010&\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048\u0006@@X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010-\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u0017R\u0016\u0010/\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R6\u00107\u001a\b\u0012\u0002\b\u0003\u0018\u0001002\f\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u0001008\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R.\u0010>\u001a\u0004\u0018\u00010\u00012\b\u0010 \u001a\u0004\u0018\u00010\u00018\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Le9/w1;", "", "<init>", "()V", "", "id", "Lkotlin/Function1;", "Le9/l2;", "Ll30/j0;", "popUpToBuilder", "c", "(ILz30/l;)V", "Le9/d;", "animBuilder", "a", "(Lz30/l;)V", "Le9/v1;", "b", "()Le9/v1;", "Le9/v1$a;", "Le9/v1$a;", "builder", "", "Z", "getLaunchSingleTop", "()Z", "d", "(Z)V", "launchSingleTop", "getRestoreState", "g", "restoreState", "value", "I", "getPopUpToId", "()I", "e", "(I)V", "popUpToId", "", "Ljava/lang/String;", "getPopUpToRoute", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "popUpToRoute", "inclusive", "saveState", "Lg40/d;", "h", "Lg40/d;", "getPopUpToRouteClass", "()Lg40/d;", "setPopUpToRouteClass", "(Lg40/d;)V", "popUpToRouteClass", "i", "Ljava/lang/Object;", "getPopUpToRouteObject", "()Ljava/lang/Object;", "setPopUpToRouteObject", "(Ljava/lang/Object;)V", "popUpToRouteObject", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1889w1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean launchSingleTop;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean restoreState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String popUpToRoute;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean inclusive;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean saveState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private d<?> popUpToRouteClass;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Object popUpToRouteObject;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C1886v1.a builder = new C1886v1.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int popUpToId = -1;

    private final void f(String str) {
        if (str != null) {
            if (r.q0(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.popUpToRoute = str;
            this.inclusive = false;
        }
    }

    public final void a(l<? super C1814d, j0> animBuilder) {
        s.i(animBuilder, "animBuilder");
        C1814d c1814d = new C1814d();
        animBuilder.invoke(c1814d);
        this.builder.b(c1814d.getEnter()).c(c1814d.getExit()).e(c1814d.getPopEnter()).f(c1814d.getPopExit());
    }

    public final C1886v1 b() {
        C1886v1.a aVar = this.builder;
        aVar.d(this.launchSingleTop);
        aVar.m(this.restoreState);
        String str = this.popUpToRoute;
        if (str != null) {
            aVar.j(str, this.inclusive, this.saveState);
        } else {
            d<?> dVar = this.popUpToRouteClass;
            if (dVar != null) {
                s.f(dVar);
                aVar.h(dVar, this.inclusive, this.saveState);
            } else {
                Object obj = this.popUpToRouteObject;
                if (obj != null) {
                    s.f(obj);
                    aVar.i(obj, this.inclusive, this.saveState);
                } else {
                    aVar.g(this.popUpToId, this.inclusive, this.saveState);
                }
            }
        }
        return aVar.a();
    }

    public final void c(int id2, l<? super C1849l2, j0> popUpToBuilder) {
        s.i(popUpToBuilder, "popUpToBuilder");
        e(id2);
        f(null);
        C1849l2 c1849l2 = new C1849l2();
        popUpToBuilder.invoke(c1849l2);
        this.inclusive = c1849l2.getInclusive();
        this.saveState = c1849l2.getSaveState();
    }

    public final void d(boolean z11) {
        this.launchSingleTop = z11;
    }

    public final void e(int i11) {
        this.popUpToId = i11;
        this.inclusive = false;
    }

    public final void g(boolean z11) {
        this.restoreState = z11;
    }
}
