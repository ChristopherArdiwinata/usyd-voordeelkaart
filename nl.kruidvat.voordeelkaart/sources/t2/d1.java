package t2;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2372a1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import o4.e;
import t2.j;
import t2.n0;
import t2.v0;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001ai\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a_\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a?\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a]\u0010%\u001a\u00020$2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b%\u0010&\u001aY\u00103\u001a\u000202*\u00020'2\u0006\u0010)\u001a\u00020(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00101\u001a\u0002002\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0016H\u0000¢\u0006\u0004\b3\u00104\u001a%\u00107\u001a\u0004\u0018\u00010+*\b\u0012\u0004\u0012\u00020+0*2\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b7\u00108\u001a#\u0010<\u001a\u00020\b*\u00020\u001c2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\bH\u0000¢\u0006\u0004\b<\u0010=\u001a#\u0010?\u001a\u00020\b*\u00020\u001c2\u0006\u0010:\u001a\u0002092\u0006\u0010>\u001a\u00020\bH\u0000¢\u0006\u0004\b?\u0010=\u001a9\u0010C\u001a\u00020$*\u00020+2\u0006\u0010)\u001a\u00020(2\u0006\u00101\u001a\u00020@2\u0014\u0010B\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010A\u0012\u0004\u0012\u00020\u000f0\rH\u0000¢\u0006\u0004\bC\u0010D\u001aQ\u0010K\u001a\u000202*\u00020'2\u0006\u00101\u001a\u0002002\u0006\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001e2\f\u0010H\u001a\b\u0012\u0004\u0012\u0002020G2\u0006\u0010I\u001a\u00020(2\u0006\u0010J\u001a\u00020\u001eH\u0000¢\u0006\u0004\bK\u0010L\"\u001a\u0010R\u001a\u00020M8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u001a\u0010U\u001a\u00020M8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u0010O\u001a\u0004\bT\u0010Q¨\u0006V"}, d2 = {"Lo4/m;", "modifier", "Lt2/j$e;", "horizontalArrangement", "Lt2/j$m;", "verticalArrangement", "Lo4/e$c;", "itemVerticalAlignment", "", "maxItemsInEachRow", "maxLines", "Lt2/o1;", "overflow", "Lkotlin/Function1;", "Lt2/p1;", "Ll30/j0;", "content", "g", "(Lo4/m;Lt2/j$e;Lt2/j$m;Lo4/e$c;IILt2/o1;Lz30/q;Lz3/q;II)V", "h", "(Lo4/m;Lt2/j$e;Lt2/j$m;Lo4/e$c;IILz30/q;Lz3/q;II)V", "maxItemsInMainAxis", "Lt2/h1;", "overflowState", "Ll5/a1;", "v", "(Lt2/j$e;Lt2/j$m;Lo4/e$c;IILt2/h1;Lz3/q;I)Ll5/a1;", "", "Ll5/v;", "children", "", "mainAxisSizes", "crossAxisSizes", "mainAxisAvailable", "mainAxisSpacing", "crossAxisSpacing", "Lf2/n;", "q", "(Ljava/util/List;[I[IIIIIILt2/h1;)J", "Ll5/x0;", "Lt2/k1;", "measurePolicy", "", "Ll5/u0;", "measurablesIterator", "Ll6/i;", "mainAxisSpacingDp", "crossAxisSpacingDp", "Lt2/y2;", "constraints", "Ll5/w0;", "m", "(Ll5/x0;Lt2/k1;Ljava/util/Iterator;FFJIILt2/h1;)Ll5/w0;", "Lt2/i1;", "info", "w", "(Ljava/util/Iterator;Lt2/i1;)Ll5/u0;", "", "isHorizontal", "crossAxisSize", "r", "(Ll5/v;ZI)I", "mainAxisSize", "p", "Ll6/c;", "Ll5/s1;", "storePlaceable", "s", "(Ll5/u0;Lt2/k1;JLz30/l;)J", "mainAxisTotalSize", "crossAxisTotalSize", "Lb4/c;", "items", "measureHelper", "outPosition", "t", "(Ll5/x0;JII[ILb4/c;Lt2/k1;[I)Ll5/w0;", "Lt2/n0;", "a", "Lt2/n0;", "getCROSS_AXIS_ALIGNMENT_TOP", "()Lt2/n0;", "CROSS_AXIS_ALIGNMENT_TOP", "b", "getCROSS_AXIS_ALIGNMENT_START", "CROSS_AXIS_ALIGNMENT_START", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n0 f70528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n0 f70529b;

    static {
        n0.Companion companion = n0.INSTANCE;
        e.Companion companion2 = o4.e.INSTANCE;
        f70528a = companion.c(companion2.l());
        f70529b = companion.b(companion2.k());
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    @l30.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(o4.m r22, t2.j.e r23, t2.j.m r24, o4.e.c r25, int r26, int r27, t2.o1 r28, final z30.q<? super t2.p1, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r29, kotlin.InterfaceC3901q r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.d1.g(o4.m, t2.j$e, t2.j$m, o4.e$c, int, int, t2.o1, z30.q, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(o4.m r21, t2.j.e r22, t2.j.m r23, o4.e.c r24, int r25, int r26, final z30.q<? super t2.p1, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r27, kotlin.InterfaceC3901q r28, final int r29, final int r30) {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.d1.h(o4.m, t2.j$e, t2.j$m, o4.e$c, int, int, z30.q, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(z30.q qVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1192950673, i11, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:113)");
            }
            qVar.invoke(q1.f70734b, interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(o4.m mVar, j.e eVar, j.m mVar2, e.c cVar, int i11, int i12, o1 o1Var, z30.q qVar, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        g(mVar, eVar, mVar2, cVar, i11, i12, o1Var, qVar, interfaceC3901q, C3905q3.a(i13 | 1), i14);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, j.e eVar, j.m mVar2, e.c cVar, int i11, int i12, z30.q qVar, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        h(mVar, eVar, mVar2, cVar, i11, i12, qVar, interfaceC3901q, C3905q3.a(i13 | 1), i14);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC2458w0 m(InterfaceC2461x0 interfaceC2461x0, k1 k1Var, Iterator<? extends InterfaceC2451u0> it, float f11, float f12, long j11, int i11, int i12, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i13;
        v0.a aVarA;
        f2.j0 j0Var;
        int i14;
        int i15;
        InterfaceC2461x0 interfaceC2461x02;
        k1 k1Var2;
        int[] iArr;
        int[] iArr2;
        long j12;
        int f51352b;
        int f51351a;
        int i16;
        f2.j0 j0Var2;
        f2.n nVarA;
        int i17;
        f2.i0 i0Var;
        f2.i0 i0Var2;
        v0.a aVar;
        int i18;
        int i19;
        int i21;
        InterfaceC2461x0 interfaceC2461x03 = interfaceC2461x0;
        k1 k1Var3 = k1Var;
        Iterator<? extends InterfaceC2451u0> it2 = it;
        b4.c cVar = new b4.c(new InterfaceC2458w0[16], 0);
        int iL = l6.c.l(j11);
        int iN = l6.c.n(j11);
        int iK = l6.c.k(j11);
        f2.j0 j0VarC = f2.r.c();
        ArrayList arrayList = new ArrayList();
        int iCeil = (int) Math.ceil(interfaceC2461x03.O1(f11));
        int iCeil2 = (int) Math.ceil(interfaceC2461x03.O1(f12));
        long jA = y2.a(0, iL, 0, iK);
        long jF = y2.f(y2.e(jA, 0, 0, 0, 0, 14, null), k1Var3.getIsHorizontal() ? l2.Horizontal : l2.Vertical);
        final kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        i1 i1Var = it2 instanceof m0 ? new i1(0, 0, interfaceC2461x03.I1(iL), interfaceC2461x03.I1(iK), null) : null;
        InterfaceC2451u0 interfaceC2451u0W = !it2.hasNext() ? null : w(it2, i1Var);
        f2.n nVarA2 = interfaceC2451u0W != null ? f2.n.a(s(interfaceC2451u0W, k1Var3, jF, new z30.l() { // from class: t2.x0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return d1.n(n0Var, (AbstractC2444s1) obj);
            }
        })) : null;
        Integer numValueOf = nVarA2 != null ? Integer.valueOf(f2.n.e(nVarA2.getPackedValue())) : null;
        Integer numValueOf2 = nVarA2 != null ? Integer.valueOf(f2.n.f(nVarA2.getPackedValue())) : null;
        Integer num = numValueOf;
        InterfaceC2451u0 interfaceC2451u0 = interfaceC2451u0W;
        f2.i0 i0Var3 = new f2.i0(0, 1, null);
        f2.i0 i0Var4 = new f2.i0(0, 1, null);
        f2.k0 k0VarB = f2.t.b();
        i1 i1Var2 = i1Var;
        v0 v0Var = new v0(i11, flowLayoutOverflowState, j11, i12, iCeil, iCeil2, null);
        int i22 = iCeil;
        v0.b bVarB = v0Var.b(it2.hasNext(), 0, f2.n.b(iL, iK), nVarA2, 0, 0, 0, false, false);
        if (bVarB.getIsLastItemInContainer()) {
            aVarA = v0Var.a(bVarB, nVarA2 != null, -1, 0, iL, 0);
            i13 = iL;
        } else {
            i13 = iL;
            aVarA = null;
        }
        Integer numValueOf3 = num;
        v0.a aVar2 = aVarA;
        f2.i0 i0Var5 = i0Var3;
        int i23 = 0;
        int i24 = 0;
        boolean z11 = false;
        int i25 = 0;
        v0.b bVar = bVarB;
        InterfaceC2451u0 interfaceC2451u0W2 = interfaceC2451u0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = i13;
        int i31 = iN;
        f2.k0 k0Var = k0VarB;
        int i32 = iK;
        while (!bVar.getIsLastItemInContainer() && interfaceC2451u0W2 != null) {
            kotlin.jvm.internal.s.f(numValueOf3);
            int iIntValue = numValueOf3.intValue();
            kotlin.jvm.internal.s.f(numValueOf2);
            f2.i0 i0Var6 = i0Var4;
            int i33 = i13;
            int i34 = i24 + iIntValue;
            int iMax = Math.max(i27, numValueOf2.intValue());
            int i35 = i29 - iIntValue;
            int i36 = i23 + 1;
            int i37 = i31;
            flowLayoutOverflowState.i(i36);
            arrayList.add(interfaceC2451u0W2);
            j0VarC.r(i23, n0Var.f45123a);
            Object objE = interfaceC2451u0W2.getParentData();
            RowColumnParentData rowColumnParentData = objE instanceof RowColumnParentData ? (RowColumnParentData) objE : null;
            if (rowColumnParentData != null) {
                rowColumnParentData.c();
            }
            int i38 = i36 - i28;
            boolean z12 = i38 < i11;
            if (i1Var2 != null) {
                if (z12) {
                    i16 = i38;
                    i18 = i26;
                } else {
                    i16 = i38;
                    i18 = i26 + 1;
                }
                int i39 = z12 ? i16 : 0;
                if (z12) {
                    int i41 = i35 - i22;
                    i19 = i41 < 0 ? 0 : i41;
                } else {
                    i19 = i33;
                }
                float fI1 = interfaceC2461x03.I1(i19);
                if (z12) {
                    j0Var2 = j0VarC;
                    i21 = i32;
                } else {
                    int i42 = (i32 - iMax) - iCeil2;
                    j0Var2 = j0VarC;
                    i21 = i42 < 0 ? 0 : i42;
                }
                i1Var2.a(i18, i39, fI1, interfaceC2461x03.I1(i21));
                l30.j0 j0Var3 = l30.j0.f45804a;
            } else {
                i16 = i38;
                j0Var2 = j0VarC;
            }
            interfaceC2451u0W2 = !it2.hasNext() ? null : w(it2, i1Var2);
            n0Var.f45123a = null;
            f2.n nVarA3 = interfaceC2451u0W2 != null ? f2.n.a(s(interfaceC2451u0W2, k1Var3, jF, new z30.l() { // from class: t2.y0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return d1.o(n0Var, (AbstractC2444s1) obj);
                }
            })) : null;
            Integer numValueOf4 = nVarA3 != null ? Integer.valueOf(f2.n.e(nVarA3.getPackedValue()) + i22) : null;
            numValueOf2 = nVarA3 != null ? Integer.valueOf(f2.n.f(nVarA3.getPackedValue())) : null;
            boolean zHasNext = it2.hasNext();
            int i43 = i26;
            long jB = f2.n.b(i35, i32);
            if (nVarA3 == null) {
                nVarA = null;
            } else {
                kotlin.jvm.internal.s.f(numValueOf4);
                int iIntValue2 = numValueOf4.intValue();
                kotlin.jvm.internal.s.f(numValueOf2);
                nVarA = f2.n.a(f2.n.b(iIntValue2, numValueOf2.intValue()));
            }
            v0.b bVarB2 = v0Var.b(zHasNext, i16, jB, nVarA, i43, i25, iMax, false, false);
            if (bVarB2.getIsLastItemInLine()) {
                int iMin = Math.min(Math.max(i37, i34), i33);
                int i44 = i25 + iMax;
                v0.a aVarA2 = v0Var.a(bVarB2, nVarA3 != null, i43, i44, i35, i16);
                i0Var = i0Var6;
                i0Var.k(iMax);
                f2.k0 k0Var2 = k0Var;
                if (z11) {
                    k0Var2.r(i43);
                }
                int i45 = (iK - i44) - iCeil2;
                k0Var = k0Var2;
                i0Var2 = i0Var5;
                i0Var2.k(i36);
                i26 = i43 + 1;
                i25 = i44 + iCeil2;
                i33 = i33;
                i28 = i36;
                numValueOf3 = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - i22) : null;
                i34 = 0;
                z11 = false;
                i17 = 0;
                i31 = iMin;
                aVar = aVarA2;
                i32 = i45;
                i29 = i33;
            } else {
                i17 = iMax;
                i0Var = i0Var6;
                i0Var2 = i0Var5;
                numValueOf3 = numValueOf4;
                i29 = i35;
                i26 = i43;
                i31 = i37;
                aVar = aVar2;
            }
            i0Var5 = i0Var2;
            aVar2 = aVar;
            k0Var = k0Var;
            i23 = i36;
            bVar = bVarB2;
            i27 = i17;
            it2 = it;
            i0Var4 = i0Var;
            j0VarC = j0Var2;
            i24 = i34;
            i13 = i33;
        }
        f2.j0 j0Var4 = j0VarC;
        f2.i0 i0Var7 = i0Var4;
        int i46 = i31;
        f2.i0 i0Var8 = i0Var5;
        f2.k0 k0Var3 = k0Var;
        if (aVar2 != null) {
            arrayList.add(aVar2.getEllipsis());
            j0Var = j0Var4;
            j0Var.r(arrayList.size() - 1, aVar2.getPlaceable());
            int i47 = i0Var8._size - 1;
            if (aVar2.getPlaceEllipsisOnLastContentLine()) {
                int i48 = i0Var8._size - 1;
                i0Var7.r(i47, Math.max(i0Var7.e(i47), f2.n.f(aVar2.getEllipsisSize())));
                i0Var8.r(i48, i0Var8.i() + 1);
                l30.j0 j0Var5 = l30.j0.f45804a;
            } else {
                i0Var7.k(f2.n.f(aVar2.getEllipsisSize()));
                i0Var8.k(i0Var8.i() + 1);
            }
        } else {
            j0Var = j0Var4;
        }
        int size = arrayList.size();
        AbstractC2444s1[] abstractC2444s1Arr = new AbstractC2444s1[size];
        for (int i49 = 0; i49 < size; i49++) {
            abstractC2444s1Arr[i49] = j0Var.b(i49);
        }
        int i51 = i0Var8._size;
        int[] iArr3 = new int[i51];
        int[] iArr4 = new int[i51];
        int[] iArr5 = i0Var8.content;
        int iMax2 = i46;
        int i52 = 0;
        int i53 = 0;
        int i54 = 0;
        while (i53 < i51) {
            int i55 = iArr5[i53];
            int iE = i0Var7.e(i53);
            if (!k0Var3.a(i53)) {
                iE = l6.c.k(jA) == Integer.MAX_VALUE ? Integer.MAX_VALUE : l6.c.k(jA) - i54;
            }
            f2.k0 k0Var4 = k0Var3;
            f2.i0 i0Var9 = i0Var7;
            int i56 = iE;
            k1 k1Var4 = k1Var3;
            ArrayList arrayList2 = arrayList;
            int i57 = i22;
            InterfaceC2458w0 interfaceC2458w0A = o3.a(k1Var4, iMax2, l6.c.m(jA), l6.c.l(jA), i56, i57, interfaceC2461x03, arrayList2, abstractC2444s1Arr, i52, i55, iArr3, i53);
            if (k1Var.getIsHorizontal()) {
                f51352b = interfaceC2458w0A.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                f51351a = interfaceC2458w0A.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            } else {
                f51352b = interfaceC2458w0A.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                f51351a = interfaceC2458w0A.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            }
            iArr4[i53] = f51351a;
            i54 += f51351a;
            iMax2 = Math.max(iMax2, f51352b);
            cVar.b(interfaceC2458w0A);
            i53++;
            arrayList = arrayList2;
            i52 = i55;
            i0Var7 = i0Var9;
            i22 = i57;
            k0Var3 = k0Var4;
            interfaceC2461x03 = interfaceC2461x0;
            k1Var3 = k1Var;
        }
        if (cVar.getSize() == 0) {
            i14 = 0;
            i15 = 0;
            interfaceC2461x02 = interfaceC2461x0;
            k1Var2 = k1Var;
            j12 = j11;
            iArr = iArr3;
            iArr2 = iArr4;
        } else {
            i14 = iMax2;
            i15 = i54;
            interfaceC2461x02 = interfaceC2461x0;
            k1Var2 = k1Var;
            iArr = iArr3;
            iArr2 = iArr4;
            j12 = j11;
        }
        return t(interfaceC2461x02, j12, i14, i15, iArr2, cVar, k1Var2, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final l30.j0 n(kotlin.jvm.internal.n0 n0Var, AbstractC2444s1 abstractC2444s1) {
        n0Var.f45123a = abstractC2444s1;
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final l30.j0 o(kotlin.jvm.internal.n0 n0Var, AbstractC2444s1 abstractC2444s1) {
        n0Var.f45123a = abstractC2444s1;
        return l30.j0.f45804a;
    }

    public static final int p(InterfaceC2454v interfaceC2454v, boolean z11, int i11) {
        return z11 ? interfaceC2454v.W(i11) : interfaceC2454v.j0(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long q(List<? extends InterfaceC2454v> list, int[] iArr, int[] iArr2, int i11, int i12, int i13, int i14, int i15, FlowLayoutOverflowState flowLayoutOverflowState) {
        if (list.isEmpty()) {
            return f2.n.b(0, 0);
        }
        v0 v0Var = new v0(i14, flowLayoutOverflowState, y2.a(0, i11, 0, Integer.MAX_VALUE), i15, i12, i13, null);
        InterfaceC2454v interfaceC2454v = (InterfaceC2454v) kotlin.collections.u.v0(list, 0);
        int i16 = interfaceC2454v != null ? iArr2[0] : 0;
        int i17 = interfaceC2454v != null ? iArr[0] : 0;
        int i18 = 0;
        if (v0Var.b(list.size() > 1, 0, f2.n.b(i11, Integer.MAX_VALUE), interfaceC2454v == null ? null : f2.n.a(f2.n.b(i17, i16)), 0, 0, 0, false, false).getIsLastItemInContainer()) {
            f2.n nVarD = flowLayoutOverflowState.d(interfaceC2454v != null, 0, 0);
            return f2.n.b(nVarD != null ? f2.n.f(nVarD.getPackedValue()) : 0, 0);
        }
        int size = list.size();
        int i19 = i11;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        while (true) {
            if (i21 >= size) {
                break;
            }
            int i26 = i19 - i17;
            int i27 = i21 + 1;
            int iMax = Math.max(i25, i16);
            InterfaceC2454v interfaceC2454v2 = (InterfaceC2454v) kotlin.collections.u.v0(list, i27);
            int i28 = interfaceC2454v2 != null ? iArr2[i27] : 0;
            int i29 = interfaceC2454v2 != null ? iArr[i27] + i12 : 0;
            int i31 = i27 - i23;
            int i32 = i24;
            int i33 = i28;
            int i34 = i29;
            v0.b bVarB = v0Var.b(i21 + 2 < list.size(), i31, f2.n.b(i26, Integer.MAX_VALUE), interfaceC2454v2 == null ? null : f2.n.a(f2.n.b(i29, i28)), i32, i18, iMax, false, false);
            if (bVarB.getIsLastItemInLine()) {
                int iF = i18 + iMax + i13;
                v0.a aVarA = v0Var.a(bVarB, interfaceC2454v2 != null, i32, iF, i26, i31);
                int i35 = i34 - i12;
                i24 = i32 + 1;
                if (bVarB.getIsLastItemInContainer()) {
                    if (aVarA != null) {
                        long ellipsisSize = aVarA.getEllipsisSize();
                        if (!aVarA.getPlaceEllipsisOnLastContentLine()) {
                            iF += f2.n.f(ellipsisSize) + i13;
                        }
                    }
                    i18 = iF;
                    i22 = i27;
                } else {
                    i25 = 0;
                    i18 = iF;
                    i17 = i35;
                    i23 = i27;
                    i19 = i11;
                }
            } else {
                i19 = i26;
                i24 = i32;
                i25 = iMax;
                i17 = i34;
            }
            i21 = i27;
            i22 = i21;
            i16 = i33;
        }
        return f2.n.b(i18 - i13, i22);
    }

    public static final int r(InterfaceC2454v interfaceC2454v, boolean z11, int i11) {
        return z11 ? interfaceC2454v.j0(i11) : interfaceC2454v.W(i11);
    }

    public static final long s(InterfaceC2451u0 interfaceC2451u0, k1 k1Var, long j11, z30.l<? super AbstractC2444s1, l30.j0> lVar) {
        if (m3.e(m3.c(interfaceC2451u0)) != 0.0f) {
            int iR = r(interfaceC2451u0, k1Var.getIsHorizontal(), Integer.MAX_VALUE);
            return f2.n.b(iR, p(interfaceC2451u0, k1Var.getIsHorizontal(), iR));
        }
        RowColumnParentData rowColumnParentDataC = m3.c(interfaceC2451u0);
        if (rowColumnParentDataC != null) {
            rowColumnParentDataC.c();
        }
        AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        lVar.invoke(abstractC2444s1N0);
        return f2.n.b(k1Var.h(abstractC2444s1N0), k1Var.b(abstractC2444s1N0));
    }

    public static final InterfaceC2458w0 t(InterfaceC2461x0 interfaceC2461x0, long j11, int i11, int i12, int[] iArr, final b4.c<InterfaceC2458w0> cVar, k1 k1Var, int[] iArr2) {
        int iK;
        int i13;
        int i14;
        boolean zE = k1Var.getIsHorizontal();
        j.m mVarR = k1Var.getVerticalArrangement();
        j.e eVarQ = k1Var.getHorizontalArrangement();
        if (zE) {
            int iO0 = i12 + (interfaceC2461x0.O0(mVarR.getSpacing()) * (cVar.getSize() - 1));
            int iM = l6.c.m(j11);
            iK = l6.c.k(j11);
            if (iO0 < iM) {
                iO0 = iM;
            }
            if (iO0 <= iK) {
                iK = iO0;
            }
            mVarR.b(interfaceC2461x0, iK, iArr, iArr2);
        } else {
            int iO02 = i12 + (interfaceC2461x0.O0(eVarQ.getSpacing()) * (cVar.getSize() - 1));
            int iM2 = l6.c.m(j11);
            int iK2 = l6.c.k(j11);
            if (iO02 < iM2) {
                iO02 = iM2;
            }
            int i15 = iO02 > iK2 ? iK2 : iO02;
            eVarQ.c(interfaceC2461x0, i15, iArr, interfaceC2461x0.getLayoutDirection(), iArr2);
            iK = i15;
        }
        int iN = l6.c.n(j11);
        int iL = l6.c.l(j11);
        if (i11 < iN) {
            i11 = iN;
        }
        if (i11 <= iL) {
            iL = i11;
        }
        if (zE) {
            i14 = iL;
            i13 = iK;
        } else {
            i13 = iL;
            i14 = iK;
        }
        return InterfaceC2461x0.U1(interfaceC2461x0, i14, i13, null, new z30.l() { // from class: t2.z0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return d1.u(cVar, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(b4.c cVar, AbstractC2444s1.a aVar) {
        Object[] objArr = cVar.content;
        int size = cVar.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            ((InterfaceC2458w0) objArr[i11]).m();
        }
        return l30.j0.f45804a;
    }

    public static final InterfaceC2372a1 v(j.e eVar, j.m mVar, e.c cVar, int i11, int i12, FlowLayoutOverflowState flowLayoutOverflowState, InterfaceC3901q interfaceC3901q, int i13) {
        if (C3804c0.m()) {
            C3804c0.q(-2010142641, i13, -1, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:470)");
        }
        boolean zX = ((((i13 & 14) ^ 6) > 4 && interfaceC3901q.X(eVar)) || (i13 & 6) == 4) | ((((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(mVar)) || (i13 & 48) == 32) | ((((i13 & 896) ^ 384) > 256 && interfaceC3901q.X(cVar)) || (i13 & 384) == 256) | ((((i13 & 7168) ^ 3072) > 2048 && interfaceC3901q.d(i11)) || (i13 & 3072) == 2048) | ((((57344 & i13) ^ 24576) > 16384 && interfaceC3901q.d(i12)) || (i13 & 24576) == 16384) | interfaceC3901q.X(flowLayoutOverflowState);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            FlowMeasurePolicy n1Var = new FlowMeasurePolicy(true, eVar, mVar, eVar.getSpacing(), n0.INSTANCE.c(cVar), mVar.getSpacing(), i11, i12, flowLayoutOverflowState, null);
            interfaceC3901q.w(n1Var);
            objE = n1Var;
        }
        FlowMeasurePolicy n1Var2 = (FlowMeasurePolicy) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return n1Var2;
    }

    private static final InterfaceC2451u0 w(Iterator<? extends InterfaceC2451u0> it, i1 i1Var) {
        try {
            if (!(it instanceof m0)) {
                return it.next();
            }
            kotlin.jvm.internal.s.f(i1Var);
            return ((m0) it).b(i1Var);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }
}
