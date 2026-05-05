package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.aswgandalf.model.GandalfCountdownComponent;
import ie0.Countdown;
import ie0.CountdownPeriod;
import java.util.Set;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;

/* JADX INFO: compiled from: CountdownComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001aI\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0087\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aK\u0010(\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00192\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010'\u001a\u00020&H\u0003¢\u0006\u0004\b(\u0010)\u001a3\u0010-\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\"2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010,\u001a\u00020&H\u0003¢\u0006\u0004\b-\u0010.¨\u0006/²\u0006\u000e\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCountdownComponent;", "component", "Lie0/n;", "countdownUseCase", "", "", "notificationsGroups", "Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onToggleNotification", "k", "(Lcom/ovolab/aswgandalf/model/GandalfCountdownComponent;Lie0/n;Ljava/util/Set;Lo4/m;Lz30/a;Lz3/q;II)V", "Lie0/k;", "countdown", "backgroundImage", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "image", "header", "headerColor", "buttonText", "buttonTextColor", "buttonBackgroundColor", "", "isNotificationActive", "p", "(Lo4/m;Lie0/k;Ljava/lang/String;Lv4/r1;Ljava/lang/String;Ljava/lang/String;Lv4/r1;Ljava/lang/String;JJZLz30/a;Lz3/q;III)V", "labelColor", "u", "(Lie0/k;JLo4/m;Lz3/q;II)V", "Lie0/l;", "countdownPeriod", "Ll6/w;", "digitSize", "label", "hasDivider", "Ll6/i;", "labelPadding", "i", "(Lie0/l;JLjava/lang/String;JZLo4/m;FLz3/q;II)V", "text", "textSize", "cornerRadius", "s", "(Ljava/lang/String;JLo4/m;FLz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void i(final ie0.CountdownPeriod r44, final long r45, final java.lang.String r47, final long r48, final boolean r50, o4.m r51, float r52, kotlin.InterfaceC3901q r53, final int r54, final int r55) {
        /*
            Method dump skipped, instruction units count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.o0.i(ie0.l, long, java.lang.String, long, boolean, o4.m, float, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(CountdownPeriod countdownPeriod, long j11, String str, long j12, boolean z11, o4.m mVar, float f11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(countdownPeriod, j11, str, j12, z11, mVar, f11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(final com.ovolab.aswgandalf.model.GandalfCountdownComponent r19, final ie0.n r20, final java.util.Set<java.lang.String> r21, o4.m r22, final z30.a<l30.j0> r23, kotlin.InterfaceC3901q r24, final int r25, final int r26) {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.o0.k(com.ovolab.aswgandalf.model.GandalfCountdownComponent, ie0.n, java.util.Set, o4.m, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(GandalfCountdownComponent gandalfCountdownComponent, ie0.n nVar, Set set, o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(gandalfCountdownComponent, nVar, set, mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final Countdown m(InterfaceC3928t5<Countdown> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(z30.a aVar, boolean z11, GandalfCountdownComponent gandalfCountdownComponent) {
        h80.a aVar2;
        aVar.invoke();
        if (z11) {
            s80.d dVar = s80.d.COUNTDOWN;
            String name = gandalfCountdownComponent.getName();
            if (name == null) {
                name = "";
            }
            String header = gandalfCountdownComponent.getHeader();
            aVar2 = new s80.c(header != null ? header : "", name, dVar, "page");
        } else {
            s80.d dVar2 = s80.d.COUNTDOWN;
            String name2 = gandalfCountdownComponent.getName();
            if (name2 == null) {
                name2 = "";
            }
            String header2 = gandalfCountdownComponent.getHeader();
            aVar2 = new s80.a(header2 != null ? header2 : "", name2, dVar2, "page");
        }
        e90.a.f25306a.a(aVar2);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(GandalfCountdownComponent gandalfCountdownComponent, ie0.n nVar, Set set, o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(gandalfCountdownComponent, nVar, set, mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010d  */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void p(o4.m r94, final ie0.Countdown r95, final java.lang.String r96, final v4.r1 r97, final java.lang.String r98, final java.lang.String r99, final v4.r1 r100, final java.lang.String r101, long r102, long r104, final boolean r106, final z30.a<l30.j0> r107, kotlin.InterfaceC3901q r108, final int r109, final int r110, final int r111) {
        /*
            Method dump skipped, instruction units count: 1629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.o0.p(o4.m, ie0.k, java.lang.String, v4.r1, java.lang.String, java.lang.String, v4.r1, java.lang.String, long, long, boolean, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(o4.m mVar, Countdown countdown, String str, v4.r1 r1Var, String str2, String str3, v4.r1 r1Var2, String str4, long j11, long j12, boolean z11, z30.a aVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        p(mVar, countdown, str, r1Var, str2, str3, r1Var2, str4, j11, j12, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void s(final java.lang.String r45, final long r46, o4.m r48, float r49, kotlin.InterfaceC3901q r50, final int r51, final int r52) {
        /*
            Method dump skipped, instruction units count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.o0.s(java.lang.String, long, o4.m, float, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(String str, long j11, o4.m mVar, float f11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        s(str, j11, mVar, f11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void u(ie0.Countdown r23, final long r24, o4.m r26, kotlin.InterfaceC3901q r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.o0.u(ie0.k, long, o4.m, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(Countdown countdown, long j11, o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        u(countdown, j11, mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
