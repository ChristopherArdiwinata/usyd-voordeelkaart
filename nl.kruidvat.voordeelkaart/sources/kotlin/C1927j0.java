package kotlin;

import com.adyen.threeds2.R;
import d8.k;
import java.util.Iterator;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.u;
import l30.j0;

/* JADX INFO: renamed from: f8.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IgnoreResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V", "Ld8/k;", "", "b", "(Ld8/k;)Z", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1927j0 {

    /* JADX INFO: renamed from: f8.j0$a */
    /* JADX INFO: compiled from: Composables.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends u implements z30.a<C1958v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f27807b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(z30.a aVar) {
            super(0);
            this.f27807b = aVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [f8.v, java.lang.Object] */
        @Override // z30.a
        public final C1958v invoke() {
            return this.f27807b.invoke();
        }
    }

    /* JADX INFO: renamed from: f8.j0$b */
    /* JADX INFO: compiled from: IgnoreResult.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class b extends p implements z30.a<C1958v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f27808b = new b();

        b() {
            super(0, C1958v.class, "<init>", "<init>()V", 0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final C1958v invoke() {
            return new C1958v();
        }
    }

    /* JADX INFO: renamed from: f8.j0$c */
    /* JADX INFO: compiled from: IgnoreResult.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27809b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i11) {
            super(2);
            this.f27809b = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C1927j0.a(interfaceC3901q, this.f27809b | 1);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public static final void a(InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1257244356);
        if (i11 == 0 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (C3804c0.m()) {
                C3804c0.q(1257244356, i11, -1, "androidx.glance.appwidget.IgnoreResult (IgnoreResult.kt:34)");
            }
            b bVar = b.f27808b;
            interfaceC3901qJ.D(-1115894518);
            interfaceC3901qJ.D(1886828752);
            if (!(interfaceC3901qJ.l() instanceof d8.b)) {
                C3873m.d();
            }
            interfaceC3901qJ.n();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(new a(bVar));
            } else {
                interfaceC3901qJ.u();
            }
            C3970z5.c(interfaceC3901qJ);
            interfaceC3901qJ.y();
            interfaceC3901qJ.W();
            interfaceC3901qJ.W();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new c(i11));
        }
    }

    public static final boolean b(k kVar) {
        if (kVar instanceof C1958v) {
            return true;
        }
        if (!(kVar instanceof d8.p)) {
            return false;
        }
        List<k> listB = ((d8.p) kVar).b();
        if (listB != null && listB.isEmpty()) {
            return false;
        }
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            if (b((k) it.next())) {
                return true;
            }
        }
        return false;
    }
}
