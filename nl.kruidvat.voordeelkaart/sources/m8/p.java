package m8;

import com.adyen.threeds2.R;
import d8.t;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;

/* JADX INFO: compiled from: Spacer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ld8/t;", "modifier", "Ll30/j0;", "a", "(Ld8/t;Lz3/q;II)V", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: compiled from: Spacer.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.a<EmittableSpacer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f49649b = new a();

        a() {
            super(0, EmittableSpacer.class, "<init>", "<init>()V", 0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final EmittableSpacer invoke() {
            return new EmittableSpacer();
        }
    }

    /* JADX INFO: compiled from: Spacer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lm8/i;", "Ld8/t;", "it", "Ll30/j0;", "a", "(Lm8/i;Ld8/t;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements z30.p<EmittableSpacer, t, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f49650b = new b();

        b() {
            super(2);
        }

        public final void a(EmittableSpacer emittableSpacer, t tVar) {
            emittableSpacer.e(tVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(EmittableSpacer emittableSpacer, t tVar) {
            a(emittableSpacer, tVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Spacer.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f49651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f49652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f49653d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(t tVar, int i11, int i12) {
            super(2);
            this.f49651b = tVar;
            this.f49652c = i11;
            this.f49653d = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            p.a(this.f49651b, interfaceC3901q, this.f49652c | 1, this.f49653d);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public static final void a(t tVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1380468206);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(tVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i13 & 3) == 2 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (i14 != 0) {
                tVar = t.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(1380468206, i13, -1, "androidx.glance.layout.Spacer (Spacer.kt:42)");
            }
            a aVar = a.f49649b;
            interfaceC3901qJ.D(-1115894518);
            interfaceC3901qJ.D(1886828752);
            if (!(interfaceC3901qJ.l() instanceof d8.b)) {
                C3873m.d();
            }
            interfaceC3901qJ.n();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(new d8.u(aVar));
            } else {
                interfaceC3901qJ.u();
            }
            C3970z5.i(C3970z5.c(interfaceC3901qJ), tVar, b.f49650b);
            interfaceC3901qJ.y();
            interfaceC3901qJ.W();
            interfaceC3901qJ.W();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new c(tVar, i11, i12));
        }
    }
}
