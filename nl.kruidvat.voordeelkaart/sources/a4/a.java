package a4;

import a4.d;
import a4.i;
import com.adyen.threeds2.R;
import h4.IntRef;
import java.util.List;
import kotlin.AbstractC3818e0;
import kotlin.C3796b;
import kotlin.C3813d2;
import kotlin.C3820e2;
import kotlin.C3843h4;
import kotlin.C3898p3;
import kotlin.C3906q4;
import kotlin.InterfaceC3810d;
import kotlin.InterfaceC3811d0;
import kotlin.InterfaceC3829f4;
import kotlin.InterfaceC3880n;
import kotlin.InterfaceC3944w0;
import kotlin.Metadata;
import kotlin.SlotWriter;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;
import l30.j0;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: ChangeList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J3\u0010\u0012\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010!\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J'\u0010%\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u001f¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010\u0003J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\u0003J\u0017\u0010/\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\b¢\u0006\u0004\b1\u0010\u0003J\u0015\u00102\u001a\u00020\b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\b¢\u0006\u0004\b4\u0010\u0003J\r\u00105\u001a\u00020\b¢\u0006\u0004\b5\u0010\u0003J\r\u00106\u001a\u00020\b¢\u0006\u0004\b6\u0010\u0003J\u001d\u00109\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J%\u0010=\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u00108\u001a\u0002072\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u001f¢\u0006\u0004\b@\u0010+J)\u0010E\u001a\u00020\b2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\b0A2\u0006\u0010D\u001a\u00020B¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\b2\b\u0010G\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\bH\u00100J;\u0010M\u001a\u00020\b\"\u0004\b\u0000\u0010I\"\u0004\b\u0001\u0010J2\u0006\u0010\u0015\u001a\u00028\u00012\u0018\u0010L\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0K¢\u0006\u0004\bM\u0010NJ\u001d\u0010Q\u001a\u00020\b2\u0006\u0010O\u001a\u00020\u001f2\u0006\u0010P\u001a\u00020\u001f¢\u0006\u0004\bQ\u0010RJ%\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001f¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\u00020\b2\u0006\u0010V\u001a\u00020\u001f¢\u0006\u0004\bW\u0010+J\u0015\u0010X\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u001f¢\u0006\u0004\bX\u0010+J\u001d\u0010[\u001a\u00020\b2\u000e\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0Y¢\u0006\u0004\b[\u0010\\J\u001b\u0010_\u001a\u00020\b2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\b0]¢\u0006\u0004\b_\u0010`J\u001d\u0010c\u001a\u00020\b2\u0006\u0010b\u001a\u00020a2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\bc\u0010dJ%\u0010g\u001a\u00020\b2\u000e\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0e2\u0006\u0010f\u001a\u00020a¢\u0006\u0004\bg\u0010hJ/\u0010n\u001a\u00020\b2\b\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010l\u001a\u00020k2\u0006\u00108\u001a\u00020m2\u0006\u0010S\u001a\u00020m¢\u0006\u0004\bn\u0010oJ%\u0010r\u001a\u00020\b2\u0006\u0010D\u001a\u00020p2\u0006\u0010l\u001a\u00020k2\u0006\u0010q\u001a\u00020m¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020\b¢\u0006\u0004\bt\u0010\u0003J!\u0010v\u001a\u00020\b2\u0006\u0010u\u001a\u00020\u00002\n\b\u0002\u0010f\u001a\u0004\u0018\u00010a¢\u0006\u0004\bv\u0010wR\u0014\u0010z\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010y¨\u0006{"}, d2 = {"La4/a;", "La4/j;", "<init>", "()V", "", "c", "()Z", "d", "Ll30/j0;", "a", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "b", "(Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "Lz3/h4;", "value", "x", "(Lz3/h4;)V", "Lz3/p3;", "scope", "y", "(Lz3/p3;)V", "E", "o", "", "", "groupSlotIndex", "J", "(Ljava/lang/Object;I)V", "Lz3/b;", "anchor", "G", "(Ljava/lang/Object;Lz3/b;I)V", "f", "(Lz3/b;Ljava/lang/Object;)V", "count", "F", "(I)V", "B", "i", "data", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Ljava/lang/Object;)V", "q", "p", "(Lz3/b;)V", "m", m20.a.f49006c, "z", "Lz3/q4;", "from", "s", "(Lz3/b;Lz3/q4;)V", "La4/c;", "fixups", "t", "(Lz3/b;Lz3/q4;La4/c;)V", "offset", "u", "Lkotlin/Function1;", "Lz3/d0;", "action", "composition", "l", "(Lz30/l;Lz3/d0;)V", "node", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "T", "V", "Lkotlin/Function2;", "block", "I", "(Ljava/lang/Object;Lz30/p;)V", "removeFrom", "moveCount", "A", "(II)V", "to", "v", "(III)V", "distance", "e", "K", "", "nodes", "k", "([Ljava/lang/Object;)V", "Lkotlin/Function0;", "effect", "C", "(Lz30/a;)V", "Lh4/o;", "effectiveNodeIndexOut", "j", "(Lh4/o;Lz3/b;)V", "", "effectiveNodeIndex", "g", "(Ljava/util/List;Lh4/o;)V", "Lz3/d2;", "resolvedState", "Lz3/e0;", "parentContext", "Lz3/e2;", "h", "(Lz3/d2;Lz3/e0;Lz3/e2;Lz3/e2;)V", "Lz3/w0;", "reference", "w", "(Lz3/w0;Lz3/e0;Lz3/e2;)V", "n", "changeList", "r", "(La4/a;Lh4/o;)V", "La4/i;", "La4/i;", "operations", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i operations = new i();

    public final void A(int removeFrom, int moveCount) {
        i iVar = this.operations;
        d.z zVar = d.z.f633c;
        iVar.j(zVar);
        i iVarA = i.b.a(iVar);
        int iD = iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts();
        int[] iArr = iVarA.intArgs;
        iArr[iD] = removeFrom;
        iArr[iD + 1] = moveCount;
        iVar.c(zVar);
    }

    public final void B() {
        this.operations.i(d.a0.f599c);
    }

    public final void C(z30.a<j0> effect) {
        i iVar = this.operations;
        d.b0 b0Var = d.b0.f601c;
        iVar.j(b0Var);
        i.b.b(i.b.a(iVar), d.t.a(0), effect);
        iVar.c(b0Var);
    }

    public final void D() {
        this.operations.i(d.c0.f603c);
    }

    public final void E(C3898p3 scope) {
        i iVar = this.operations;
        d.d0 d0Var = d.d0.f605c;
        iVar.j(d0Var);
        i.b.b(i.b.a(iVar), d.t.a(0), scope);
        iVar.c(d0Var);
    }

    public final void F(int count) {
        i iVar = this.operations;
        d.e0 e0Var = d.e0.f607c;
        iVar.j(e0Var);
        i iVarA = i.b.a(iVar);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = count;
        iVar.c(e0Var);
    }

    public final void G(Object value, C3796b anchor, int groupSlotIndex) {
        i iVar = this.operations;
        d.f0 f0Var = d.f0.f609c;
        iVar.j(f0Var);
        i iVarA = i.b.a(iVar);
        i.b.c(iVarA, d.t.a(0), value, d.t.a(1), anchor);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = groupSlotIndex;
        iVar.c(f0Var);
    }

    public final void H(Object data) {
        i iVar = this.operations;
        d.g0 g0Var = d.g0.f611c;
        iVar.j(g0Var);
        i.b.b(i.b.a(iVar), d.t.a(0), data);
        iVar.c(g0Var);
    }

    public final <T, V> void I(V value, p<? super T, ? super V, j0> block) {
        i iVar = this.operations;
        d.h0 h0Var = d.h0.f613c;
        iVar.j(h0Var);
        i iVarA = i.b.a(iVar);
        int iA = d.t.a(0);
        int iA2 = d.t.a(1);
        s.g(block, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        i.b.c(iVarA, iA, value, iA2, (p) u0.f(block, 2));
        iVar.c(h0Var);
    }

    public final void J(Object value, int groupSlotIndex) {
        i iVar = this.operations;
        d.i0 i0Var = d.i0.f615c;
        iVar.j(i0Var);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), value);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = groupSlotIndex;
        iVar.c(i0Var);
    }

    public final void K(int count) {
        i iVar = this.operations;
        d.j0 j0Var = d.j0.f617c;
        iVar.j(j0Var);
        i iVarA = i.b.a(iVar);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = count;
        iVar.c(j0Var);
    }

    public final void L(Object node) {
        if (node instanceof InterfaceC3880n) {
            this.operations.i(d.k0.f619c);
        }
    }

    public final void a() {
        this.operations.a();
    }

    public final void b(InterfaceC3810d<?> applier, SlotWriter slots, InterfaceC3829f4 rememberManager, f errorContext) {
        this.operations.d(applier, slots, rememberManager, errorContext);
    }

    public final boolean c() {
        return this.operations.f();
    }

    public final boolean d() {
        return this.operations.g();
    }

    public final void e(int distance) {
        i iVar = this.operations;
        d.a aVar = d.a.f598c;
        iVar.j(aVar);
        i iVarA = i.b.a(iVar);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = distance;
        iVar.c(aVar);
    }

    public final void f(C3796b anchor, Object value) {
        i iVar = this.operations;
        d.b bVar = d.b.f600c;
        iVar.j(bVar);
        i.b.c(i.b.a(iVar), d.t.a(0), anchor, d.t.a(1), value);
        iVar.c(bVar);
    }

    public final void g(List<? extends Object> nodes, IntRef effectiveNodeIndex) {
        if (nodes.isEmpty()) {
            return;
        }
        i iVar = this.operations;
        d.C0001d c0001d = d.C0001d.f604c;
        iVar.j(c0001d);
        i.b.c(i.b.a(iVar), d.t.a(1), nodes, d.t.a(0), effectiveNodeIndex);
        iVar.c(c0001d);
    }

    public final void h(C3813d2 resolvedState, AbstractC3818e0 parentContext, C3820e2 from, C3820e2 to2) {
        i iVar = this.operations;
        d.e eVar = d.e.f606c;
        iVar.j(eVar);
        i.b.d(i.b.a(iVar), d.t.a(0), resolvedState, d.t.a(1), parentContext, d.t.a(3), to2, d.t.a(2), from);
        iVar.c(eVar);
    }

    public final void i() {
        this.operations.i(d.f.f608c);
    }

    public final void j(IntRef effectiveNodeIndexOut, C3796b anchor) {
        i iVar = this.operations;
        d.g gVar = d.g.f610c;
        iVar.j(gVar);
        i.b.c(i.b.a(iVar), d.t.a(0), effectiveNodeIndexOut, d.t.a(1), anchor);
        iVar.c(gVar);
    }

    public final void k(Object[] nodes) {
        if (nodes.length == 0) {
            return;
        }
        i iVar = this.operations;
        d.h hVar = d.h.f612c;
        iVar.j(hVar);
        i.b.b(i.b.a(iVar), d.t.a(0), nodes);
        iVar.c(hVar);
    }

    public final void l(l<? super InterfaceC3811d0, j0> action, InterfaceC3811d0 composition) {
        i iVar = this.operations;
        d.i iVar2 = d.i.f614c;
        iVar.j(iVar2);
        i.b.c(i.b.a(iVar), d.t.a(0), action, d.t.a(1), composition);
        iVar.c(iVar2);
    }

    public final void m() {
        this.operations.i(d.j.f616c);
    }

    public final void n() {
        this.operations.i(d.k.f618c);
    }

    public final void o(C3898p3 scope) {
        i iVar = this.operations;
        d.l lVar = d.l.f620c;
        iVar.j(lVar);
        i.b.b(i.b.a(iVar), d.t.a(0), scope);
        iVar.c(lVar);
    }

    public final void p(C3796b anchor) {
        i iVar = this.operations;
        d.m mVar = d.m.f621c;
        iVar.j(mVar);
        i.b.b(i.b.a(iVar), d.t.a(0), anchor);
        iVar.c(mVar);
    }

    public final void q() {
        this.operations.i(d.n.f622c);
    }

    public final void r(a changeList, IntRef effectiveNodeIndex) {
        if (changeList.d()) {
            i iVar = this.operations;
            d.c cVar = d.c.f602c;
            iVar.j(cVar);
            i.b.c(i.b.a(iVar), d.t.a(0), changeList, d.t.a(1), effectiveNodeIndex);
            iVar.c(cVar);
        }
    }

    public final void s(C3796b anchor, C3906q4 from) {
        i iVar = this.operations;
        d.p pVar = d.p.f624c;
        iVar.j(pVar);
        i.b.c(i.b.a(iVar), d.t.a(0), anchor, d.t.a(1), from);
        iVar.c(pVar);
    }

    public final void t(C3796b anchor, C3906q4 from, c fixups) {
        i iVar = this.operations;
        d.q qVar = d.q.f625c;
        iVar.j(qVar);
        i.b.e(i.b.a(iVar), d.t.a(0), anchor, d.t.a(1), from, d.t.a(2), fixups);
        iVar.c(qVar);
    }

    public final void u(int offset) {
        i iVar = this.operations;
        d.r rVar = d.r.f626c;
        iVar.j(rVar);
        i iVarA = i.b.a(iVar);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = offset;
        iVar.c(rVar);
    }

    public final void v(int to2, int from, int count) {
        i iVar = this.operations;
        d.s sVar = d.s.f627c;
        iVar.j(sVar);
        i iVarA = i.b.a(iVar);
        int iD = iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts();
        int[] iArr = iVarA.intArgs;
        iArr[iD + 1] = to2;
        iArr[iD] = from;
        iArr[iD + 2] = count;
        iVar.c(sVar);
    }

    public final void w(InterfaceC3944w0 composition, AbstractC3818e0 parentContext, C3820e2 reference) {
        i iVar = this.operations;
        d.v vVar = d.v.f629c;
        iVar.j(vVar);
        i.b.e(i.b.a(iVar), d.t.a(0), composition, d.t.a(1), parentContext, d.t.a(2), reference);
        iVar.c(vVar);
    }

    public final void x(C3843h4 value) {
        i iVar = this.operations;
        d.w wVar = d.w.f630c;
        iVar.j(wVar);
        i.b.b(i.b.a(iVar), d.t.a(0), value);
        iVar.c(wVar);
    }

    public final void y(C3898p3 scope) {
        i iVar = this.operations;
        d.x xVar = d.x.f631c;
        iVar.j(xVar);
        i.b.b(i.b.a(iVar), d.t.a(0), scope);
        iVar.c(xVar);
    }

    public final void z() {
        this.operations.i(d.y.f632c);
    }
}
