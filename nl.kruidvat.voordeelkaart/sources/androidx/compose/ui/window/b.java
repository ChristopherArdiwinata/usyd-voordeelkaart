package androidx.compose.ui.window;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.AbstractC2444s1;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import l30.j0;
import n5.g;
import o4.m;
import u5.g0;
import u5.i0;

/* JADX INFO: compiled from: AndroidDialog.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0006\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r²\u0006\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "Landroidx/compose/ui/window/m;", "properties", "content", "a", "(Lz30/a;Landroidx/compose/ui/window/m;Lz30/p;Lz3/q;II)V", "Lo4/m;", "modifier", "c", "(Lo4/m;Lz30/p;Lz3/q;II)V", "currentContent", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f5134b;

        /* JADX INFO: renamed from: androidx.compose.ui.window.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/window/b$a$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0056a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f5135a;

            public C0056a(o oVar) {
                this.f5135a = oVar;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f5135a.dismiss();
                this.f5135a.h();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o oVar) {
            super(1);
            this.f5134b = oVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 c3812d1) {
            this.f5134b.show();
            return new C0056a(this.f5134b);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class C0057b extends kotlin.jvm.internal.u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f5136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f5137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m f5138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l6.u f5139e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0057b(o oVar, z30.a<j0> aVar, m mVar, l6.u uVar) {
            super(0);
            this.f5136b = oVar;
            this.f5137c = aVar;
            this.f5138d = mVar;
            this.f5139e = uVar;
        }

        public final void a() {
            this.f5136b.l(this.f5137c, this.f5138d, this.f5139e);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f5140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f5141c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, j0> f5142d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f5143e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f5144f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z30.a<j0> aVar, m mVar, z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, int i11, int i12) {
            super(2);
            this.f5140b = aVar;
            this.f5141c = mVar;
            this.f5142d = pVar;
            this.f5143e = i11;
            this.f5144f = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            b.a(this.f5140b, this.f5141c, this.f5142d, interfaceC3901q, C3905q3.a(this.f5143e | 1), this.f5144f);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<z30.p<InterfaceC3901q, Integer, j0>> f5145b;

        /* JADX INFO: compiled from: AndroidDialog.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<i0, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f5146b = new a();

            a() {
                super(1);
            }

            public final void a(i0 i0Var) {
                g0.h(i0Var);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
                a(i0Var);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(InterfaceC3928t5<? extends z30.p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t5) {
            super(2);
            this.f5145b = interfaceC3928t5;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(346960332, i11, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:213)");
            }
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = a.f5146b;
                interfaceC3901q.w(objE);
            }
            b.c(u5.w.d(companion, false, (z30.l) objE, 1, null), b.b(this.f5145b), interfaceC3901q, 0, 0);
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

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/UUID;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/UUID;"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.a<UUID> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f5147b = new e();

        e() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 0, 0})
    static final class f implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f5148a = new f();

        /* JADX INFO: compiled from: AndroidDialog.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<AbstractC2444s1> f5149b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(List<? extends AbstractC2444s1> list) {
                super(1);
                this.f5149b = list;
            }

            public final void a(AbstractC2444s1.a aVar) {
                List<AbstractC2444s1> list = this.f5149b;
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    AbstractC2444s1.a.M(aVar, list.get(i11), 0, 0, 0.0f, 4, null);
                }
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        f() {
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int iN = 0;
            int iM = 0;
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC2444s1 abstractC2444s1N0 = list.get(i11).n0(j11);
                iN = Math.max(iN, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                iM = Math.max(iM, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                arrayList.add(abstractC2444s1N0);
            }
            if (list.isEmpty()) {
                iN = l6.c.n(j11);
                iM = l6.c.m(j11);
            }
            return InterfaceC2461x0.U1(interfaceC2461x0, iN, iM, null, new a(arrayList), 4, null);
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o4.m f5150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, j0> f5151c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f5152d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f5153e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(o4.m mVar, z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, int i11, int i12) {
            super(2);
            this.f5150b = mVar;
            this.f5151c = pVar;
            this.f5152d = i11;
            this.f5153e = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            b.c(this.f5150b, this.f5151c, interfaceC3901q, C3905q3.a(this.f5152d | 1), this.f5153e);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(z30.a<l30.j0> r21, androidx.compose.ui.window.m r22, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r23, kotlin.InterfaceC3901q r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.b.a(z30.a, androidx.compose.ui.window.m, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z30.p<InterfaceC3901q, Integer, j0> b(InterfaceC3928t5<? extends z30.p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t5) {
        return (z30.p) interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(o4.m mVar, z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1090521195);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(1090521195, i13, -1, "androidx.compose.ui.window.DialogLayout (AndroidDialog.android.kt:687)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = f.f5148a;
                interfaceC3901qJ.w(objE);
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE;
            int i15 = ((i13 >> 3) & 14) | 384 | ((i13 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            int i16 = ((i15 << 6) & 896) | 6;
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            pVar.invoke(interfaceC3901qJ, Integer.valueOf((i16 >> 6) & 14));
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new g(mVar, pVar, i11, i12));
        }
    }
}
