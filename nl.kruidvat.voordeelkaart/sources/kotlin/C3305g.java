package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC3870l3;
import kotlin.C3305g;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.l0;
import l30.j0;
import l6.i;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.h3;
import t2.i0;
import t2.j;
import t2.s;
import t2.y;
import v4.e4;
import v4.r1;
import w3.a2;
import y3.l;
import z30.p;

/* JADX INFO: renamed from: v3.g, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a?\u0010\b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a«\u0001\u0010\u0018\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u008f\u0001\u0010\u001c\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010 \u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00162\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b \u0010!\"\u001a\u0010&\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u001a\u0010)\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%\"\u0014\u0010+\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#\"\u0014\u0010-\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010#\"\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u0014\u00102\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00100\"\u0014\u00104\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100\"\u0014\u00105\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00100\" \u0010<\u001a\b\u0012\u0004\u0012\u000207068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "Lo4/m;", "modifier", "Landroidx/compose/ui/window/m;", "properties", "content", "l", "(Lz30/a;Lo4/m;Landroidx/compose/ui/window/m;Lz30/p;Lz3/q;II)V", "confirmButton", "dismissButton", "icon", OTUXParamsKeys.OT_UX_TITLE, "text", "Lv4/e4;", "shape", "Lv4/r1;", "containerColor", "iconContentColor", "titleContentColor", "textContentColor", "Ll6/i;", "tonalElevation", "j", "(Lz30/a;Lz30/p;Lo4/m;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lv4/e4;JJJJFLandroidx/compose/ui/window/m;Lz3/q;II)V", OTUXParamsKeys.OT_UX_BUTTONS, "buttonContentColor", "f", "(Lz30/p;Lo4/m;Lz30/p;Lz30/p;Lz30/p;Lv4/e4;JFJJJJLz3/q;III)V", "mainAxisSpacing", "crossAxisSpacing", "h", "(FFLz30/p;Lz3/q;I)V", "a", "F", "v", "()F", "DialogMinWidth", "b", "u", "DialogMaxWidth", "c", "ButtonsMainAxisSpacing", "d", "ButtonsCrossAxisSpacing", "Lt2/h3;", "e", "Lt2/h3;", "DialogPadding", "IconPadding", "g", "TitlePadding", "TextPadding", "Lz3/l3;", "Lv3/h0;", "i", "Lz3/l3;", "getLocalBasicAlertDialogOverride", "()Lz3/l3;", "LocalBasicAlertDialogOverride", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3305g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h3 f77909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h3 f77910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final h3 f77911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final h3 f77912h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f77905a = i.j(280);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f77906b = i.j(560);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f77907c = i.j(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f77908d = i.j(12);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AbstractC3870l3<InterfaceC3321h0> f77913i = C3881n0.h(null, new z30.a() { // from class: v3.c
        @Override // z30.a
        public final Object invoke() {
            return C3305g.n();
        }
    }, 1, null);

    /* JADX INFO: renamed from: v3.g$a */
    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f77917d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f77918e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f77919f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f77920g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77921h;

        /* JADX INFO: renamed from: v3.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AlertDialog.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1157a implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i0 f77922a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77923b;

            /* JADX WARN: Multi-variable type inference failed */
            C1157a(i0 i0Var, p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
                this.f77922a = i0Var;
                this.f77923b = pVar;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(-1128150638, i11, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:318)");
                }
                i0 i0Var = this.f77922a;
                m mVarL = e3.l(m.INSTANCE, C3305g.f77910f);
                e.Companion companion = e.INSTANCE;
                m mVarC = i0Var.c(mVarL, companion.g());
                p<InterfaceC3901q, Integer, j0> pVar = this.f77923b;
                InterfaceC2455v0 interfaceC2455v0I = s.i(companion.o(), false);
                int iA = C3873m.a(interfaceC3901q, 0);
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                m mVarE = k.e(interfaceC3901q, mVarC);
                g.Companion companion2 = g.INSTANCE;
                z30.a<g> aVarB = companion2.b();
                if (interfaceC3901q.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q.J();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(aVarB);
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                p<g, Integer, j0> pVarC = companion2.c();
                if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                    interfaceC3901qC.w(Integer.valueOf(iA));
                    interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
                }
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                y yVar = y.f70889a;
                pVar.invoke(interfaceC3901q, 0);
                interfaceC3901q.y();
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

        /* JADX INFO: renamed from: v3.g$a$b */
        /* JADX INFO: compiled from: AlertDialog.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i0 f77924a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77925b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77926c;

            /* JADX WARN: Multi-variable type inference failed */
            b(i0 i0Var, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2) {
                this.f77924a = i0Var;
                this.f77925b = pVar;
                this.f77926c = pVar2;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(71284337, i11, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:328)");
                }
                m mVarC = this.f77924a.c(e3.l(m.INSTANCE, C3305g.f77911g), this.f77925b == null ? e.INSTANCE.k() : e.INSTANCE.g());
                p<InterfaceC3901q, Integer, j0> pVar = this.f77926c;
                InterfaceC2455v0 interfaceC2455v0I = s.i(e.INSTANCE.o(), false);
                int iA = C3873m.a(interfaceC3901q, 0);
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                m mVarE = k.e(interfaceC3901q, mVarC);
                g.Companion companion = g.INSTANCE;
                z30.a<g> aVarB = companion.b();
                if (interfaceC3901q.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q.J();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(aVarB);
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
                p<g, Integer, j0> pVarC = companion.c();
                if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                    interfaceC3901qC.w(Integer.valueOf(iA));
                    interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
                }
                C3970z5.i(interfaceC3901qC, mVarE, companion.e());
                y yVar = y.f70889a;
                pVar.invoke(interfaceC3901q, 0);
                interfaceC3901q.y();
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

        /* JADX INFO: renamed from: v3.g$a$c */
        /* JADX INFO: compiled from: AlertDialog.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class c implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i0 f77927a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77928b;

            /* JADX WARN: Multi-variable type inference failed */
            c(i0 i0Var, p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
                this.f77927a = i0Var;
                this.f77928b = pVar;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(705583346, i11, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:349)");
                }
                i0 i0Var = this.f77927a;
                m mVarL = e3.l(i0Var.a(m.INSTANCE, 1.0f, false), C3305g.f77912h);
                e.Companion companion = e.INSTANCE;
                m mVarC = i0Var.c(mVarL, companion.k());
                p<InterfaceC3901q, Integer, j0> pVar = this.f77928b;
                InterfaceC2455v0 interfaceC2455v0I = s.i(companion.o(), false);
                int iA = C3873m.a(interfaceC3901q, 0);
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                m mVarE = k.e(interfaceC3901q, mVarC);
                g.Companion companion2 = g.INSTANCE;
                z30.a<g> aVarB = companion2.b();
                if (interfaceC3901q.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q.J();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(aVarB);
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                p<g, Integer, j0> pVarC = companion2.c();
                if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                    interfaceC3901qC.w(Integer.valueOf(iA));
                    interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
                }
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                y yVar = y.f70889a;
                pVar.invoke(interfaceC3901q, 0);
                interfaceC3901q.y();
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

        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, long j11, long j12, long j13, long j14, p<? super InterfaceC3901q, ? super Integer, j0> pVar4) {
            this.f77914a = pVar;
            this.f77915b = pVar2;
            this.f77916c = pVar3;
            this.f77917d = j11;
            this.f77918e = j12;
            this.f77919f = j13;
            this.f77920g = j14;
            this.f77921h = pVar4;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-652798794, i11, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:315)");
            }
            m.Companion companion = m.INSTANCE;
            m mVarL = e3.l(companion, C3305g.f77909e);
            p<InterfaceC3901q, Integer, j0> pVar = this.f77914a;
            p<InterfaceC3901q, Integer, j0> pVar2 = this.f77915b;
            p<InterfaceC3901q, Integer, j0> pVar3 = this.f77916c;
            long j11 = this.f77917d;
            long j12 = this.f77918e;
            long j13 = this.f77919f;
            long j14 = this.f77920g;
            p<InterfaceC3901q, Integer, j0> pVar4 = this.f77921h;
            j.m mVarK = j.f70622a.k();
            e.Companion companion2 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion2.k(), interfaceC3901q, 0);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarL);
            g.Companion companion3 = g.INSTANCE;
            z30.a<g> aVarB = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            p<g, Integer, j0> pVarC = companion3.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            if (pVar == null) {
                interfaceC3901q.Y(346092326);
            } else {
                interfaceC3901q.Y(346092327);
                C3881n0.c(C3412n1.a().d(r1.j(j11)), h4.m.e(-1128150638, true, new C1157a(j0Var, pVar), interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
            }
            interfaceC3901q.R();
            if (pVar2 == null) {
                interfaceC3901q.Y(346396529);
            } else {
                interfaceC3901q.Y(346396530);
                a2.b(j12, C3514td.e(l.f89136a.f(), interfaceC3901q, 6), h4.m.e(71284337, true, new b(j0Var, pVar, pVar2), interfaceC3901q, 54), interfaceC3901q, 384);
            }
            interfaceC3901q.R();
            if (pVar3 == null) {
                interfaceC3901q.Y(347174009);
            } else {
                interfaceC3901q.Y(347174010);
                a2.b(j13, C3514td.e(l.f89136a.i(), interfaceC3901q, 6), h4.m.e(705583346, true, new c(j0Var, pVar3), interfaceC3901q, 54), interfaceC3901q, 384);
            }
            interfaceC3901q.R();
            m mVarC = j0Var.c(companion, companion2.j());
            InterfaceC2455v0 interfaceC2455v0I = s.i(companion2.o(), false);
            int iA2 = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            m mVarE2 = k.e(interfaceC3901q, mVarC);
            z30.a<g> aVarB2 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            p<g, Integer, j0> pVarC2 = companion3.c();
            if (interfaceC3901qC2.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            y yVar = y.f70889a;
            a2.b(j14, C3514td.e(l.f89136a.b(), interfaceC3901q, 6), pVar4, interfaceC3901q, 0);
            interfaceC3901q.y();
            interfaceC3901q.y();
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

    /* JADX INFO: renamed from: v3.g$b */
    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f77929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f77930b;

        b(float f11, float f12) {
            this.f77929a = f11;
            this.f77930b = f12;
        }

        private static final boolean c(List<AbstractC2444s1> list, l0 l0Var, InterfaceC2461x0 interfaceC2461x0, float f11, long j11, AbstractC2444s1 abstractC2444s1) {
            return list.isEmpty() || (l0Var.f45121a + interfaceC2461x0.O0(f11)) + abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() <= l6.c.l(j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 e(List list, InterfaceC2461x0 interfaceC2461x0, float f11, int i11, List list2, AbstractC2444s1.a aVar) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                List list3 = (List) list.get(i12);
                int size2 = list3.size();
                int[] iArr = new int[size2];
                int i13 = 0;
                while (i13 < size2) {
                    iArr[i13] = ((AbstractC2444s1) list3.get(i13)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + (i13 < u.p(list3) ? interfaceC2461x0.O0(f11) : 0);
                    i13++;
                }
                int[] iArr2 = new int[size2];
                j.f70622a.f().c(interfaceC2461x0, i11, iArr, interfaceC2461x0.getLayoutDirection(), iArr2);
                int size3 = list3.size();
                for (int i14 = 0; i14 < size3; i14++) {
                    AbstractC2444s1.a.C(aVar, (AbstractC2444s1) list3.get(i14), iArr2[i14], ((Number) list2.get(i12)).intValue(), 0.0f, 4, null);
                }
            }
            return j0.f45804a;
        }

        private static final void g(List<List<AbstractC2444s1>> list, l0 l0Var, InterfaceC2461x0 interfaceC2461x0, float f11, List<AbstractC2444s1> list2, List<Integer> list3, l0 l0Var2, List<Integer> list4, l0 l0Var3, l0 l0Var4) {
            if (!list.isEmpty()) {
                l0Var.f45121a += interfaceC2461x0.O0(f11);
            }
            list.add(0, u.k1(list2));
            list3.add(Integer.valueOf(l0Var2.f45121a));
            list4.add(Integer.valueOf(l0Var.f45121a));
            l0Var.f45121a += l0Var2.f45121a;
            l0Var3.f45121a = Math.max(l0Var3.f45121a, l0Var4.f45121a);
            list2.clear();
            l0Var4.f45121a = 0;
            l0Var2.f45121a = 0;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(final InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            final ArrayList arrayList3 = new ArrayList();
            l0 l0Var = new l0();
            l0 l0Var2 = new l0();
            ArrayList arrayList4 = new ArrayList();
            l0 l0Var3 = new l0();
            l0 l0Var4 = new l0();
            float f11 = this.f77929a;
            float f12 = this.f77930b;
            int size = list.size();
            int i11 = 0;
            while (i11 < size) {
                ArrayList arrayList5 = arrayList;
                l0 l0Var5 = l0Var2;
                AbstractC2444s1 abstractC2444s1N0 = list.get(i11).n0(j11);
                int i12 = i11;
                l0 l0Var6 = l0Var3;
                l0Var3 = l0Var6;
                int i13 = size;
                if (c(arrayList4, l0Var6, interfaceC2461x0, f11, j11, abstractC2444s1N0)) {
                    arrayList = arrayList5;
                    l0Var2 = l0Var5;
                } else {
                    arrayList = arrayList5;
                    l0Var2 = l0Var5;
                    g(arrayList, l0Var2, interfaceC2461x0, f12, arrayList4, arrayList2, l0Var4, arrayList3, l0Var, l0Var3);
                }
                if (!arrayList4.isEmpty()) {
                    l0Var3.f45121a += interfaceC2461x0.O0(f11);
                }
                arrayList4.add(abstractC2444s1N0);
                l0Var3.f45121a += abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                l0Var4.f45121a = Math.max(l0Var4.f45121a, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                i11 = i12 + 1;
                size = i13;
            }
            if (!arrayList4.isEmpty()) {
                g(arrayList, l0Var2, interfaceC2461x0, this.f77930b, arrayList4, arrayList2, l0Var4, arrayList3, l0Var, l0Var3);
            }
            final int iMax = Math.max(l0Var.f45121a, l6.c.n(j11));
            int iMax2 = Math.max(l0Var2.f45121a, l6.c.m(j11));
            final float f13 = this.f77929a;
            final ArrayList arrayList6 = arrayList;
            return InterfaceC2461x0.U1(interfaceC2461x0, iMax, iMax2, null, new z30.l() { // from class: v3.h
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3305g.b.e(arrayList6, interfaceC2461x0, f13, iMax, arrayList3, (AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: renamed from: v3.g$c */
    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e4 f77934d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f77935e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f77936f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f77937g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f77938h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f77939i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77940j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77941k;

        /* JADX INFO: renamed from: v3.g$c$a */
        /* JADX INFO: compiled from: AlertDialog.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77942a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77943b;

            /* JADX INFO: renamed from: v3.g$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AlertDialog.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C1158a implements p<InterfaceC3901q, Integer, j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77944a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77945b;

                /* JADX WARN: Multi-variable type inference failed */
                C1158a(p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2) {
                    this.f77944a = pVar;
                    this.f77945b = pVar2;
                }

                public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                    if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(-459506658, i11, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:272)");
                    }
                    p<InterfaceC3901q, Integer, j0> pVar = this.f77944a;
                    if (pVar == null) {
                        interfaceC3901q.Y(-1102039173);
                    } else {
                        interfaceC3901q.Y(795734342);
                        pVar.invoke(interfaceC3901q, 0);
                    }
                    interfaceC3901q.R();
                    this.f77945b.invoke(interfaceC3901q, 0);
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

            /* JADX WARN: Multi-variable type inference failed */
            a(p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2) {
                this.f77942a = pVar;
                this.f77943b = pVar2;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(1367541877, i11, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous>.<anonymous> (AlertDialog.kt:268)");
                }
                C3305g.h(C3305g.f77907c, C3305g.f77908d, h4.m.e(-459506658, true, new C1158a(this.f77942a, this.f77943b), interfaceC3901q, 54), interfaceC3901q, 438);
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

        /* JADX WARN: Multi-variable type inference failed */
        c(p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, e4 e4Var, long j11, float f11, long j12, long j13, long j14, p<? super InterfaceC3901q, ? super Integer, j0> pVar4, p<? super InterfaceC3901q, ? super Integer, j0> pVar5) {
            this.f77931a = pVar;
            this.f77932b = pVar2;
            this.f77933c = pVar3;
            this.f77934d = e4Var;
            this.f77935e = j11;
            this.f77936f = f11;
            this.f77937g = j12;
            this.f77938h = j13;
            this.f77939i = j14;
            this.f77940j = pVar4;
            this.f77941k = pVar5;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(527420759, i11, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous> (AlertDialog.kt:266)");
            }
            C3305g.f(h4.m.e(1367541877, true, new a(this.f77940j, this.f77941k), interfaceC3901q, 54), null, this.f77931a, this.f77932b, this.f77933c, this.f77934d, this.f77935e, this.f77936f, C3292f1.j(l.f89136a.a(), interfaceC3901q, 6), this.f77937g, this.f77938h, this.f77939i, interfaceC3901q, 6, 0, 2);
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

    static {
        float f11 = 24;
        f77909e = e3.e(i.j(f11));
        float f12 = 16;
        f77910f = e3.i(0.0f, 0.0f, 0.0f, i.j(f12), 7, null);
        f77911g = e3.i(0.0f, 0.0f, 0.0f, i.j(f12), 7, null);
        f77912h = e3.i(0.0f, 0.0f, 0.0f, i.j(f11), 7, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r29, o4.m r30, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r31, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r32, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r33, final v4.e4 r34, final long r35, final float r37, final long r38, final long r40, final long r42, final long r44, kotlin.InterfaceC3901q r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instruction units count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3305g.f(z30.p, o4.m, z30.p, z30.p, z30.p, v4.e4, long, float, long, long, long, long, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(p pVar, m mVar, p pVar2, p pVar3, p pVar4, e4 e4Var, long j11, float f11, long j12, long j13, long j14, long j15, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        f(pVar, mVar, pVar2, pVar3, pVar4, e4Var, j11, f11, j12, j13, j14, j15, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    public static final void h(final float f11, final float f12, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-917637668);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.c(f11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.c(f12) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-917637668, i12, -1, "androidx.compose.material3.AlertDialogFlowRow (AlertDialog.kt:379)");
            }
            boolean z11 = ((i12 & 14) == 4) | ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new b(f11, f12);
                interfaceC3901qJ.w(objE);
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE;
            int i13 = (i12 >> 6) & 14;
            m.Companion companion = m.INSTANCE;
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, companion);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
            int i14 = ((i13 << 6) & 896) | 6;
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            pVar.invoke(interfaceC3901qJ, Integer.valueOf((i14 >> 6) & 14));
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3305g.i(f11, f12, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(float f11, float f12, p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        h(f11, f12, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    public static final void j(final z30.a<j0> aVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final m mVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, final p<? super InterfaceC3901q, ? super Integer, j0> pVar3, final p<? super InterfaceC3901q, ? super Integer, j0> pVar4, final p<? super InterfaceC3901q, ? super Integer, j0> pVar5, final e4 e4Var, final long j11, final long j12, final long j13, final long j14, final float f11, final androidx.compose.ui.window.m mVar2, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar6;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar7;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar8;
        int i14;
        float f12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-867616355);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(aVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            pVar6 = pVar;
            i13 |= interfaceC3901qJ.G(pVar6) ? 32 : 16;
        } else {
            pVar6 = pVar;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(mVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            pVar7 = pVar2;
            i13 |= interfaceC3901qJ.G(pVar7) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        } else {
            pVar7 = pVar2;
        }
        if ((i11 & 24576) == 0) {
            pVar8 = pVar3;
            i13 |= interfaceC3901qJ.G(pVar8) ? 16384 : 8192;
        } else {
            pVar8 = pVar3;
        }
        if ((i11 & 196608) == 0) {
            i13 |= interfaceC3901qJ.G(pVar4) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= interfaceC3901qJ.G(pVar5) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= interfaceC3901qJ.X(e4Var) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= interfaceC3901qJ.e(j11) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= interfaceC3901qJ.e(j12) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (interfaceC3901qJ.e(j13) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.e(j14) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            f12 = f11;
            i14 |= interfaceC3901qJ.c(f12) ? 256 : 128;
        } else {
            f12 = f11;
        }
        if ((i12 & 3072) == 0) {
            i14 |= interfaceC3901qJ.X(mVar2) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        int i15 = i14;
        if (interfaceC3901qJ.q(((i13 & 306783379) == 306783378 && (i15 & 1171) == 1170) ? false : true, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-867616355, i13, i15, "androidx.compose.material3.AlertDialogImpl (AlertDialog.kt:260)");
            }
            l(aVar, mVar, mVar2, h4.m.e(527420759, true, new c(pVar8, pVar4, pVar5, e4Var, j11, f12, j12, j13, j14, pVar7, pVar6), interfaceC3901qJ, 54), interfaceC3901qJ, (i13 & 14) | 3072 | ((i13 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | ((i15 >> 3) & 896), 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3305g.k(aVar, pVar, mVar, pVar2, pVar3, pVar4, pVar5, e4Var, j11, j12, j13, j14, f11, mVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(z30.a aVar, p pVar, m mVar, p pVar2, p pVar3, p pVar4, p pVar5, e4 e4Var, long j11, long j12, long j13, long j14, float f11, androidx.compose.ui.window.m mVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(aVar, pVar, mVar, pVar2, pVar3, pVar4, pVar5, e4Var, j11, j12, j13, j14, f11, mVar2, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(final z30.a<l30.j0> r19, o4.m r20, androidx.compose.ui.window.m r21, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r22, kotlin.InterfaceC3901q r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3305g.l(z30.a, o4.m, androidx.compose.ui.window.m, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(z30.a aVar, m mVar, androidx.compose.ui.window.m mVar2, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(aVar, mVar, mVar2, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3321h0 n() {
        return C3457q1.f79092a;
    }

    public static final float u() {
        return f77906b;
    }

    public static final float v() {
        return f77905a;
    }
}
