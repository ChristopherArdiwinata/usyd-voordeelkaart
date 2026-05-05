package kotlin;

import androidx.compose.ui.window.v;
import com.adyen.threeds2.R;
import i2.a1;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n2.BorderStroke;
import n2.g3;
import o4.m;
import t2.h3;
import t2.i0;
import v4.e4;
import v4.m4;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidMenu.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0095\u0001\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0083\u0001\u0010&\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\b&\u0010'\"\u001a\u0010,\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"", "expanded", "Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "Lo4/m;", "modifier", "Ll6/k;", "offset", "Ln2/g3;", "scrollState", "Landroidx/compose/ui/window/v;", "properties", "Lv4/e4;", "shape", "Lv4/r1;", "containerColor", "Ll6/i;", "tonalElevation", "shadowElevation", "Ln2/x;", "border", "Lkotlin/Function1;", "Lt2/i0;", "content", "d", "(ZLz30/a;Lo4/m;JLn2/g3;Landroidx/compose/ui/window/v;Lv4/e4;JFFLn2/x;Lz30/q;Lz3/q;III)V", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "Lv3/k3;", "colors", "Lt2/h3;", "contentPadding", "Lr2/m;", "interactionSource", "e", "(Lz30/p;Lz30/a;Lo4/m;Lz30/p;Lz30/p;ZLv3/k3;Lt2/h3;Lr2/m;Lz3/q;II)V", "a", "Landroidx/compose/ui/window/v;", "getDefaultMenuProperties", "()Landroidx/compose/ui/window/v;", "DefaultMenuProperties", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3410n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v f78697a = new v(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: v3.n$a */
    /* JADX INFO: compiled from: AndroidMenu.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f78698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1<Boolean> f78699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<m4> f78700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g3 f78701d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e4 f78702e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f78703f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f78704g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f78705h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ BorderStroke f78706i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ q<i0, InterfaceC3901q, Integer, j0> f78707j;

        /* JADX WARN: Multi-variable type inference failed */
        a(m mVar, a1<Boolean> a1Var, InterfaceC3848i2<m4> interfaceC3848i2, g3 g3Var, e4 e4Var, long j11, float f11, float f12, BorderStroke borderStroke, q<? super i0, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
            this.f78698a = mVar;
            this.f78699b = a1Var;
            this.f78700c = interfaceC3848i2;
            this.f78701d = g3Var;
            this.f78702e = e4Var;
            this.f78703f = j11;
            this.f78704g = f11;
            this.f78705h = f12;
            this.f78706i = borderStroke;
            this.f78707j = qVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) throws Throwable {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-917492520, i11, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)");
            }
            C3429o3.d(this.f78698a, this.f78699b, this.f78700c, this.f78701d, this.f78702e, this.f78703f, this.f78704g, this.f78705h, this.f78706i, this.f78707j, interfaceC3901q, (a1.f36005d << 3) | 384);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) throws Throwable {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final boolean r37, final z30.a<l30.j0> r38, o4.m r39, long r40, n2.g3 r42, androidx.compose.ui.window.v r43, v4.e4 r44, long r45, float r47, float r48, n2.BorderStroke r49, final z30.q<? super t2.i0, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r50, kotlin.InterfaceC3901q r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instruction units count: 927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3410n.d(boolean, z30.a, o4.m, long, n2.g3, androidx.compose.ui.window.v, v4.e4, long, float, float, n2.x, z30.q, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r23, final z30.a<l30.j0> r24, o4.m r25, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r26, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r27, boolean r28, kotlin.C3369k3 r29, t2.h3 r30, r2.m r31, kotlin.InterfaceC3901q r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3410n.e(z30.p, z30.a, o4.m, z30.p, z30.p, boolean, v3.k3, t2.h3, r2.m, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(p pVar, z30.a aVar, m mVar, p pVar2, p pVar3, boolean z11, C3369k3 c3369k3, h3 h3Var, r2.m mVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(pVar, aVar, mVar, pVar2, pVar3, z11, c3369k3, h3Var, mVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(InterfaceC3848i2 interfaceC3848i2, l6.q qVar, l6.q qVar2) {
        interfaceC3848i2.setValue(m4.b(C3429o3.l(qVar, qVar2)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(boolean z11, z30.a aVar, m mVar, long j11, g3 g3Var, v vVar, e4 e4Var, long j12, float f11, float f12, BorderStroke borderStroke, q qVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        d(z11, aVar, mVar, j11, g3Var, vVar, e4Var, j12, f11, f12, borderStroke, qVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }
}
