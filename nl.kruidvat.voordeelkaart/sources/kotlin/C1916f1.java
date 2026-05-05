package kotlin;

import android.os.Build;
import android.os.Bundle;
import com.adyen.threeds2.R;
import d8.j;
import h4.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3970z5;
import kotlin.InterfaceC1919g1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.l;
import z30.p;

/* JADX INFO: renamed from: f8.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SizeBox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a0\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"Ll6/l;", "size", "Lf8/g1;", "sizeMode", "Lkotlin/Function0;", "Ll30/j0;", "content", "b", "(JLf8/g1;Lz30/p;Lz3/q;I)V", "minSize", "a", "(Lf8/g1;JLz30/p;Lz3/q;I)V", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1916f1 {

    /* JADX INFO: renamed from: f8.f1$a */
    /* JADX INFO: compiled from: SizeBox.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1919g1 f27702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f27703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f27704d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f27705e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(InterfaceC1919g1 interfaceC1919g1, long j11, p<? super InterfaceC3901q, ? super Integer, j0> pVar, int i11) {
            super(2);
            this.f27702b = interfaceC1919g1;
            this.f27703c = j11;
            this.f27704d = pVar;
            this.f27705e = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C1916f1.a(this.f27702b, this.f27703c, this.f27704d, interfaceC3901q, this.f27705e | 1);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: f8.f1$b */
    /* JADX INFO: compiled from: SizeBox.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll6/l;", "a", "()J"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements z30.a<l> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f27706b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j11) {
            super(0);
            this.f27706b = j11;
        }

        public final long a() {
            return this.f27706b;
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l invoke() {
            return l.c(a());
        }
    }

    /* JADX INFO: renamed from: f8.f1$c */
    /* JADX INFO: compiled from: SizeBox.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f27707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f27708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC1919g1 f27709d;

        /* JADX INFO: renamed from: f8.f1$c$a */
        /* JADX INFO: compiled from: SizeBox.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.a<EmittableSizeBox> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f27710b = new a();

            a() {
                super(0, EmittableSizeBox.class, "<init>", "<init>()V", 0);
            }

            @Override // z30.a
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final EmittableSizeBox invoke() {
                return new EmittableSizeBox();
            }
        }

        /* JADX INFO: renamed from: f8.f1$c$b */
        /* JADX INFO: compiled from: SizeBox.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf8/y;", "Ll6/l;", "it", "Ll30/j0;", "a", "(Lf8/y;J)V"}, k = 3, mv = {1, 8, 0})
        static final class b extends u implements p<EmittableSizeBox, l, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final b f27711b = new b();

            b() {
                super(2);
            }

            public final void a(EmittableSizeBox emittableSizeBox, long j11) {
                emittableSizeBox.j(j11);
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ j0 invoke(EmittableSizeBox emittableSizeBox, l lVar) {
                a(emittableSizeBox, lVar.getPackedValue());
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: f8.f1$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SizeBox.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf8/y;", "Lf8/g1;", "it", "Ll30/j0;", "a", "(Lf8/y;Lf8/g1;)V"}, k = 3, mv = {1, 8, 0})
        static final class C0397c extends u implements p<EmittableSizeBox, InterfaceC1919g1, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0397c f27712b = new C0397c();

            C0397c() {
                super(2);
            }

            public final void a(EmittableSizeBox emittableSizeBox, InterfaceC1919g1 interfaceC1919g1) {
                emittableSizeBox.k(interfaceC1919g1);
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ j0 invoke(EmittableSizeBox emittableSizeBox, InterfaceC1919g1 interfaceC1919g1) {
                a(emittableSizeBox, interfaceC1919g1);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(p<? super InterfaceC3901q, ? super Integer, j0> pVar, long j11, InterfaceC1919g1 interfaceC1919g1) {
            super(2);
            this.f27707b = pVar;
            this.f27708c = j11;
            this.f27709d = interfaceC1919g1;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1209815847, i11, -1, "androidx.glance.appwidget.SizeBox.<anonymous> (SizeBox.kt:74)");
            }
            a aVar = a.f27710b;
            long j11 = this.f27708c;
            InterfaceC1919g1 interfaceC1919g1 = this.f27709d;
            p<InterfaceC3901q, Integer, j0> pVar = this.f27707b;
            interfaceC3901q.D(578571862);
            interfaceC3901q.D(-548224868);
            if (!(interfaceC3901q.l() instanceof d8.b)) {
                C3873m.d();
            }
            interfaceC3901q.n();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVar);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, l.c(j11), b.f27711b);
            C3970z5.i(interfaceC3901qC, interfaceC1919g1, C0397c.f27712b);
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            interfaceC3901q.W();
            interfaceC3901q.W();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: f8.f1$d */
    /* JADX INFO: compiled from: SizeBox.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f27713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1919g1 f27714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f27715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f27716e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(long j11, InterfaceC1919g1 interfaceC1919g1, p<? super InterfaceC3901q, ? super Integer, j0> pVar, int i11) {
            super(2);
            this.f27713b = j11;
            this.f27714c = interfaceC1919g1;
            this.f27715d = pVar;
            this.f27716e = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C1916f1.b(this.f27713b, this.f27714c, this.f27715d, interfaceC3901q, this.f27716e | 1);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public static final void a(InterfaceC1919g1 interfaceC1919g1, long j11, p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar2;
        Set<l> setA;
        InterfaceC1919g1 interfaceC1919g12 = interfaceC1919g1;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1526030150);
        if ((i11 & 6) == 0) {
            int i13 = i11 & 8;
            i12 = (interfaceC3901qJ.X(interfaceC1919g12) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            pVar2 = pVar;
            i12 |= interfaceC3901qJ.X(pVar2) ? 256 : 128;
        } else {
            pVar2 = pVar;
        }
        int i14 = i12;
        if ((i14 & 147) == 146 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (C3804c0.m()) {
                C3804c0.q(1526030150, i14, -1, "androidx.glance.appwidget.ForEachSize (SizeBox.kt:94)");
            }
            if (interfaceC1919g12 instanceof InterfaceC1919g1.c) {
                interfaceC3901qJ.D(-1173540356);
                interfaceC3901qJ.W();
                setA = kotlin.collections.u.e(l.c(j11));
            } else if (interfaceC1919g12 instanceof InterfaceC1919g1.a) {
                interfaceC3901qJ.D(-1173538668);
                if (Build.VERSION.SDK_INT >= 31) {
                    interfaceC3901qJ.D(-2019914396);
                    Bundle bundle = (Bundle) interfaceC3901qJ.Q(C1932l.a());
                    interfaceC3901qJ.D(-1173535336);
                    boolean zE = interfaceC3901qJ.e(j11);
                    Object objE = interfaceC3901qJ.E();
                    if (zE || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new b(j11);
                        interfaceC3901qJ.w(objE);
                    }
                    interfaceC3901qJ.W();
                    setA = C1914f.d(bundle, (z30.a) objE);
                    interfaceC3901qJ.W();
                } else {
                    interfaceC3901qJ.D(-2019826759);
                    setA = C1914f.f((Bundle) interfaceC3901qJ.Q(C1932l.a()));
                    if (setA.isEmpty()) {
                        setA = kotlin.collections.u.e(l.c(j11));
                    }
                    interfaceC3901qJ.W();
                }
                interfaceC3901qJ.W();
            } else {
                if (!(interfaceC1919g12 instanceof InterfaceC1919g1.b)) {
                    interfaceC3901qJ.D(-1173645715);
                    interfaceC3901qJ.W();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3901qJ.D(-2019661188);
                if (Build.VERSION.SDK_INT >= 31) {
                    setA = ((InterfaceC1919g1.b) interfaceC1919g12).a();
                } else {
                    InterfaceC1919g1.b bVar = (InterfaceC1919g1.b) interfaceC1919g12;
                    long packedValue = C1914f.o(bVar.a()).get(0).getPackedValue();
                    List<l> listF = C1914f.f((Bundle) interfaceC3901qJ.Q(C1932l.a()));
                    Collection arrayList = new ArrayList(kotlin.collections.u.y(listF, 10));
                    Iterator<T> it = listF.iterator();
                    while (it.hasNext()) {
                        l lVarH = C1914f.h(((l) it.next()).getPackedValue(), bVar.a());
                        arrayList.add(l.c(lVarH != null ? lVarH.getPackedValue() : packedValue));
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = kotlin.collections.u.q(l.c(packedValue), l.c(packedValue));
                    }
                    setA = arrayList;
                }
                interfaceC3901qJ.W();
            }
            List listI0 = kotlin.collections.u.i0(setA);
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(listI0, 10));
            Iterator it2 = listI0.iterator();
            while (it2.hasNext()) {
                b(((l) it2.next()).getPackedValue(), interfaceC1919g12, pVar2, interfaceC3901qJ, ((i14 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i14 & 896));
                arrayList2.add(j0.f45804a);
                interfaceC1919g12 = interfaceC1919g1;
                pVar2 = pVar;
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new a(interfaceC1919g1, j11, pVar, i11));
        }
    }

    public static final void b(long j11, InterfaceC1919g1 interfaceC1919g1, p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-53921383);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.e(j11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            int i13 = i11 & 64;
            i12 |= interfaceC3901qJ.X(interfaceC1919g1) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.X(pVar) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (C3804c0.m()) {
                C3804c0.q(-53921383, i12, -1, "androidx.glance.appwidget.SizeBox (SizeBox.kt:72)");
            }
            C3881n0.d(new C3877m3[]{j.c().d(l.c(j11))}, m.b(interfaceC3901qJ, -1209815847, true, new c(pVar, j11, interfaceC1919g1)), interfaceC3901qJ, 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new d(j11, interfaceC1919g1, pVar, i11));
        }
    }
}
