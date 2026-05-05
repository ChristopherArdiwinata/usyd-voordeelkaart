package kotlin;

import androidx.compose.ui.platform.a2;
import androidx.compose.ui.platform.c1;
import androidx.compose.ui.platform.y1;
import b6.FontWeight;
import b6.a0;
import b6.m;
import b6.z;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.e;
import l6.i;
import o4.k;
import o4.m;
import t2.x3;
import x5.TextStyle;
import x5.c4;
import z30.l;
import z30.q;

/* JADX INFO: compiled from: HeightInLinesModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "Lx5/b4;", "textStyle", "", "minLines", "maxLines", "b", "(Lo4/m;Lx5/b4;II)Lo4/m;", "Ll30/j0;", "e", "(II)V", "", "typeface", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v2 {

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class a extends u implements l<a2, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f12070c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextStyle f12071d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i11, int i12, TextStyle textStyle) {
            super(1);
            this.f12069b = i11;
            this.f12070c = i12;
            this.f12071d = textStyle;
        }

        public final void a(a2 a2Var) {
            a2Var.b("heightInLines");
            a2Var.getProperties().b("minLines", Integer.valueOf(this.f12069b));
            a2Var.getProperties().b("maxLines", Integer.valueOf(this.f12070c));
            a2Var.getProperties().b("textStyle", this.f12071d);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(a2 a2Var) {
            a(a2Var);
            return j0.f45804a;
        }
    }

    public static final m b(m mVar, final TextStyle textStyle, final int i11, final int i12) {
        return k.b(mVar, y1.b() ? new a(i11, i12, textStyle) : y1.a(), new q() { // from class: c3.u2
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return v2.c(i11, i12, textStyle, (m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(int i11, int i12, TextStyle textStyle, m mVar, InterfaceC3901q interfaceC3901q, int i13) {
        long j11;
        interfaceC3901q.Y(408240218);
        if (C3804c0.m()) {
            C3804c0.q(408240218, i13, -1, "androidx.compose.foundation.text.heightInLines.<anonymous> (HeightInLinesModifier.kt:62)");
        }
        e(i11, i12);
        if (i11 == 1 && i12 == Integer.MAX_VALUE) {
            m.Companion companion = m.INSTANCE;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return companion;
        }
        e eVar = (e) interfaceC3901q.Q(c1.h());
        m.b bVar = (m.b) interfaceC3901q.Q(c1.j());
        l6.u uVar = (l6.u) interfaceC3901q.Q(c1.n());
        boolean zX = interfaceC3901q.X(textStyle) | interfaceC3901q.d(uVar.ordinal());
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = c4.d(textStyle, uVar);
            interfaceC3901q.w(objE);
        }
        TextStyle textStyle2 = (TextStyle) objE;
        boolean zX2 = interfaceC3901q.X(bVar) | interfaceC3901q.X(textStyle2);
        Object objE2 = interfaceC3901q.E();
        if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            b6.m mVarJ = textStyle2.j();
            FontWeight fontWeightO = textStyle2.o();
            if (fontWeightO == null) {
                fontWeightO = FontWeight.INSTANCE.f();
            }
            z zVarM = textStyle2.m();
            int value = zVarM != null ? zVarM.getValue() : z.INSTANCE.b();
            a0 a0VarN = textStyle2.n();
            objE2 = bVar.a(mVarJ, fontWeightO, value, a0VarN != null ? a0VarN.getValue() : a0.INSTANCE.a());
            interfaceC3901q.w(objE2);
        }
        InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) objE2;
        boolean zX3 = interfaceC3901q.X(d(interfaceC3928t5)) | interfaceC3901q.X(eVar) | interfaceC3901q.X(bVar) | interfaceC3901q.X(textStyle) | interfaceC3901q.d(uVar.ordinal());
        Object objE3 = interfaceC3901q.E();
        if (zX3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            j11 = 4294967295L;
            objE3 = Integer.valueOf((int) (o4.a(textStyle2, eVar, bVar, o4.d(), 1) & 4294967295L));
            interfaceC3901q.w(objE3);
        } else {
            j11 = 4294967295L;
        }
        int iIntValue = ((Number) objE3).intValue();
        boolean zX4 = interfaceC3901q.X(textStyle) | interfaceC3901q.X(eVar) | interfaceC3901q.X(bVar) | interfaceC3901q.d(uVar.ordinal()) | interfaceC3901q.X(d(interfaceC3928t5));
        Object objE4 = interfaceC3901q.E();
        if (zX4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = Integer.valueOf((int) (o4.a(textStyle2, eVar, bVar, o4.d() + '\n' + o4.d(), 2) & j11));
            interfaceC3901q.w(objE4);
        }
        int iIntValue2 = ((Number) objE4).intValue() - iIntValue;
        Integer numValueOf = i11 == 1 ? null : Integer.valueOf(((i11 - 1) * iIntValue2) + iIntValue);
        Integer numValueOf2 = i12 != Integer.MAX_VALUE ? Integer.valueOf(iIntValue + (iIntValue2 * (i12 - 1))) : null;
        o4.m mVarJ2 = x3.j(o4.m.INSTANCE, numValueOf != null ? eVar.I1(numValueOf.intValue()) : i.INSTANCE.c(), numValueOf2 != null ? eVar.I1(numValueOf2.intValue()) : i.INSTANCE.c());
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarJ2;
    }

    private static final Object d(InterfaceC3928t5<? extends Object> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    public static final void e(int i11, int i12) {
        if (!(i11 > 0 && i12 > 0)) {
            s2.e.a("both minLines " + i11 + " and maxLines " + i12 + " must be greater than zero");
        }
        if (i11 <= i12) {
            return;
        }
        s2.e.a("minLines " + i11 + " must be less than or equal to maxLines " + i12);
    }
}
