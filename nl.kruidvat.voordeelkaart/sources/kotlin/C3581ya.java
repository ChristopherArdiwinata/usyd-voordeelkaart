package kotlin;

import androidx.compose.ui.platform.a2;
import androidx.compose.ui.platform.y1;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3581ya;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.e;
import l6.i;
import l6.o;
import o4.k;
import o4.m;
import t2.s2;
import t2.x3;
import y3.d0;
import y3.z;
import z30.l;
import z30.q;

/* JADX INFO: renamed from: v3.ya, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010 \u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0019¨\u0006#²\u0006\f\u0010!\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lv3/ya;", "", "<init>", "()V", "Lo4/m;", "modifier", "Ll6/i;", OTUXParamsKeys.OT_UX_HEIGHT, "Lv4/r1;", "color", "Ll30/j0;", "b", "(Lo4/m;FJLz3/q;II)V", "Lv3/wa;", "currentTabPosition", "j", "(Lo4/m;Lv3/wa;)Lo4/m;", "F", "g", "()F", "ScrollableTabRowMinTabWidth", "c", "f", "ScrollableTabRowEdgeStartPadding", "d", "(Lz3/q;I)J", "primaryContainerColor", "h", "secondaryContainerColor", "e", "primaryContentColor", "i", "secondaryContentColor", "currentTabWidth", "indicatorOffset", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3581ya {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3581ya f79765a = new C3581ya();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ScrollableTabRowMinTabWidth = i.j(90);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ScrollableTabRowEdgeStartPadding = i.j(52);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f79768d = 0;

    /* JADX INFO: renamed from: v3.ya$a */
    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class a extends u implements l<a2, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TabPosition f79769b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TabPosition tabPosition) {
            super(1);
            this.f79769b = tabPosition;
        }

        public final void a(a2 a2Var) {
            a2Var.b("tabIndicatorOffset");
            a2Var.c(this.f79769b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(a2 a2Var) {
            a(a2Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.ya$b */
    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements q<m, InterfaceC3901q, Integer, m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TabPosition f79770a;

        b(TabPosition tabPosition) {
            this.f79770a = tabPosition;
        }

        private static final float c(InterfaceC3928t5<i> interfaceC3928t5) {
            return interfaceC3928t5.getValue().getValue();
        }

        private static final float d(InterfaceC3928t5<i> interfaceC3928t5) {
            return interfaceC3928t5.getValue().getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final o e(InterfaceC3928t5 interfaceC3928t5, e eVar) {
            return o.c(o.d((((long) eVar.O0(d(interfaceC3928t5))) << 32) | (((long) 0) & 4294967295L)));
        }

        public final m b(m mVar, InterfaceC3901q interfaceC3901q, int i11) {
            interfaceC3901q.Y(-1541271084);
            if (C3804c0.m()) {
                C3804c0.q(-1541271084, i11, -1, "androidx.compose.material3.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:1108)");
            }
            float width = this.f79770a.getWidth();
            y3.u uVar = y3.u.DefaultSpatial;
            InterfaceC3928t5<i> interfaceC3928t5D = i2.e.d(width, C3296f5.b(uVar, interfaceC3901q, 6), null, null, interfaceC3901q, 0, 12);
            final InterfaceC3928t5<i> interfaceC3928t5D2 = i2.e.d(this.f79770a.getLeft(), C3296f5.b(uVar, interfaceC3901q, 6), null, null, interfaceC3901q, 0, 12);
            m mVarC = x3.C(x3.h(mVar, 0.0f, 1, null), o4.e.INSTANCE.d(), false, 2, null);
            boolean zX = interfaceC3901q.X(interfaceC3928t5D2);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: v3.za
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3581ya.b.e(interfaceC3928t5D2, (e) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            m mVarW = x3.w(s2.c(mVarC, (l) objE), c(interfaceC3928t5D));
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return mVarW;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ m invoke(m mVar, InterfaceC3901q interfaceC3901q, Integer num) {
            return b(mVar, interfaceC3901q, num.intValue());
        }
    }

    private C3581ya() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(C3581ya c3581ya, m mVar, float f11, long j11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c3581ya.b(mVar, f11, j11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(o4.m r21, float r22, long r23, kotlin.InterfaceC3901q r25, final int r26, final int r27) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3581ya.b(o4.m, float, long, z3.q, int, int):void");
    }

    public final long d(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-2069154037, i11, -1, "androidx.compose.material3.TabRowDefaults.<get-primaryContainerColor> (TabRow.kt:998)");
        }
        long j11 = C3292f1.j(z.f89567a.d(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public final long e(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1410362619, i11, -1, "androidx.compose.material3.TabRowDefaults.<get-primaryContentColor> (TabRow.kt:1014)");
        }
        long j11 = C3292f1.j(z.f89567a.c(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public final float f() {
        return ScrollableTabRowEdgeStartPadding;
    }

    public final float g() {
        return ScrollableTabRowMinTabWidth;
    }

    public final long h(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1938007129, i11, -1, "androidx.compose.material3.TabRowDefaults.<get-secondaryContainerColor> (TabRow.kt:1002)");
        }
        long j11 = C3292f1.j(d0.f88917a.b(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public final long i(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1166419479, i11, -1, "androidx.compose.material3.TabRowDefaults.<get-secondaryContentColor> (TabRow.kt:1018)");
        }
        long j11 = C3292f1.j(d0.f88917a.a(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    @l30.e
    public final m j(m mVar, TabPosition tabPosition) {
        return k.b(mVar, y1.b() ? new a(tabPosition) : y1.a(), new b(tabPosition));
    }
}
