package kotlin;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d8.t;
import f40.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.z;
import m8.Alignment;
import m8.q;
import r8.d;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: f8.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutSelection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a-\u0010\u001a\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001d\u001a\u00020\f*\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aJ\u0010$\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0000ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010'\u001a\u00020\u0000*\u00020&H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001b\u0010+\u001a\u00020&*\u00020&2\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,\" \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.\"\u0014\u00102\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101\"\u001a\u00104\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u00101\u001a\u0004\b0\u00103\"\u0018\u00108\u001a\u000205*\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00069"}, d2 = {"Lf8/p0;", "l", "(Lf8/p0;)Lf8/p0;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lf8/h1;", "g", "(Lf8/p0;Lf8/p0;)Lf8/h1;", "Lf8/m1;", "translationContext", "Ld8/t;", "modifier", "", "aliasIndex", "Lf8/z0;", "a", "(Lf8/m1;Ld8/t;I)Lf8/z0;", "Lf8/r0;", "type", "j", "(Lf8/r0;Ld8/t;)Ljava/lang/Integer;", "Landroid/widget/RemoteViews;", "Lf8/k0;", "d", "(Landroid/widget/RemoteViews;Lf8/m1;Lf8/r0;Ld8/t;)Lf8/k0;", "childLayout", "e", "(Landroid/widget/RemoteViews;Lf8/m1;ILd8/t;)Lf8/k0;", "pos", "i", "(Landroid/widget/RemoteViews;Lf8/m1;ILf8/p0;Lf8/p0;)I", "numChildren", "Lm8/a$b;", "horizontalAlignment", "Lm8/a$c;", "verticalAlignment", "c", "(Landroid/widget/RemoteViews;Lf8/m1;Lf8/r0;ILd8/t;Lm8/a$b;Lm8/a$c;)Lf8/k0;", "Lr8/d;", "k", "(Lr8/d;)Lf8/p0;", "Landroid/content/Context;", "context", "h", "(Lr8/d;Landroid/content/Context;)Lr8/d;", "", "Ljava/util/Map;", "LayoutMap", "b", "I", "RootAliasTypeCount", "()I", "TopLevelLayoutsCount", "", "f", "(Lf8/k0;)Z", "isSimple", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1942o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<EnumC1951r0, Integer> f27860a = r0.l(z.a(EnumC1951r0.Text, Integer.valueOf(C1959v0.f28127n6)), z.a(EnumC1951r0.List, Integer.valueOf(C1959v0.f28030f5)), z.a(EnumC1951r0.CheckBox, Integer.valueOf(C1959v0.A2)), z.a(EnumC1951r0.CheckBoxBackport, Integer.valueOf(C1959v0.B2)), z.a(EnumC1951r0.Button, Integer.valueOf(C1959v0.f28135o2)), z.a(EnumC1951r0.Swtch, Integer.valueOf(C1959v0.P5)), z.a(EnumC1951r0.SwtchBackport, Integer.valueOf(C1959v0.Q5)), z.a(EnumC1951r0.Frame, Integer.valueOf(C1959v0.f28112m3)), z.a(EnumC1951r0.ImageCrop, Integer.valueOf(C1959v0.f28256y3)), z.a(EnumC1951r0.ImageCropDecorative, Integer.valueOf(C1959v0.C3)), z.a(EnumC1951r0.ImageFit, Integer.valueOf(C1959v0.f28209u4)), z.a(EnumC1951r0.ImageFitDecorative, Integer.valueOf(C1959v0.f28257y4)), z.a(EnumC1951r0.ImageFillBounds, Integer.valueOf(C1959v0.W3)), z.a(EnumC1951r0.ImageFillBoundsDecorative, Integer.valueOf(C1959v0.f27969a4)), z.a(EnumC1951r0.LinearProgressIndicator, Integer.valueOf(C1959v0.T4)), z.a(EnumC1951r0.CircularProgressIndicator, Integer.valueOf(C1959v0.Y2)), z.a(EnumC1951r0.VerticalGridOneColumn, Integer.valueOf(C1959v0.f28080j7)), z.a(EnumC1951r0.VerticalGridTwoColumns, Integer.valueOf(C1959v0.H7)), z.a(EnumC1951r0.VerticalGridThreeColumns, Integer.valueOf(C1959v0.f28224v7)), z.a(EnumC1951r0.VerticalGridFourColumns, Integer.valueOf(C1959v0.X6)), z.a(EnumC1951r0.VerticalGridFiveColumns, Integer.valueOf(C1959v0.L6)), z.a(EnumC1951r0.VerticalGridAutoFit, Integer.valueOf(C1959v0.f28271z6)), z.a(EnumC1951r0.RadioButton, Integer.valueOf(C1959v0.f28174r5)), z.a(EnumC1951r0.RadioButtonBackport, Integer.valueOf(C1959v0.f28186s5)));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f27861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f27862c;

    /* JADX INFO: renamed from: f8.o0$a */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends u implements p<q, t.b, q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f27863b = new a();

        public a() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q invoke(q qVar, t.b bVar) {
            return bVar instanceof q ? bVar : qVar;
        }
    }

    /* JADX INFO: renamed from: f8.o0$b */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends u implements p<m8.j, t.b, m8.j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f27864b = new b();

        public b() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.j invoke(m8.j jVar, t.b bVar) {
            return bVar instanceof m8.j ? bVar : jVar;
        }
    }

    /* JADX INFO: renamed from: f8.o0$c */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class c extends u implements p<q, t.b, q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f27865b = new c();

        public c() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q invoke(q qVar, t.b bVar) {
            return bVar instanceof q ? bVar : qVar;
        }
    }

    /* JADX INFO: renamed from: f8.o0$d */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class d extends u implements p<m8.j, t.b, m8.j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f27866b = new d();

        public d() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.j invoke(m8.j jVar, t.b bVar) {
            return bVar instanceof m8.j ? bVar : jVar;
        }
    }

    /* JADX INFO: renamed from: f8.o0$e */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class e extends u implements p<q, t.b, q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f27867b = new e();

        public e() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q invoke(q qVar, t.b bVar) {
            return bVar instanceof q ? bVar : qVar;
        }
    }

    /* JADX INFO: renamed from: f8.o0$f */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class f extends u implements p<m8.j, t.b, m8.j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f27868b = new f();

        public f() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.j invoke(m8.j jVar, t.b bVar) {
            return bVar instanceof m8.j ? bVar : jVar;
        }
    }

    /* JADX INFO: renamed from: f8.o0$g */
    /* JADX INFO: compiled from: LayoutSelection.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ld8/t$b;", "it", "", "a", "(Ld8/t$b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class g extends u implements l<t.b, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f27869b = new g();

        g() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t.b bVar) {
            return true;
        }
    }

    /* JADX INFO: renamed from: f8.o0$h */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class h extends u implements p<C1899a, t.b, C1899a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f27870b = new h();

        public h() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C1899a invoke(C1899a c1899a, t.b bVar) {
            return bVar instanceof C1899a ? bVar : c1899a;
        }
    }

    /* JADX INFO: renamed from: f8.o0$i */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class i extends u implements p<q, t.b, q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f27871b = new i();

        public i() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q invoke(q qVar, t.b bVar) {
            return bVar instanceof q ? bVar : qVar;
        }
    }

    /* JADX INFO: renamed from: f8.o0$j */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class j extends u implements p<m8.j, t.b, m8.j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f27872b = new j();

        public j() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.j invoke(m8.j jVar, t.b bVar) {
            return bVar instanceof m8.j ? bVar : jVar;
        }
    }

    static {
        int size = C1909d0.f().size();
        f27861b = size;
        f27862c = Build.VERSION.SDK_INT >= 31 ? C1909d0.h() : C1909d0.h() / size;
    }

    public static final RemoteViewsInfo a(TranslationContext translationContext, t tVar, int i11) {
        Object objH;
        Object objH2;
        r8.d dVar;
        r8.d dVar2;
        Context context = translationContext.getContext();
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 31) {
            if (i11 >= C1909d0.h()) {
                throw new IllegalArgumentException(("Index of the root view cannot be more than " + C1909d0.h() + ", currently " + i11).toString());
            }
            EnumC1945p0 enumC1945p0 = EnumC1945p0.Wrap;
            SizeSelector sizeSelector = new SizeSelector(enumC1945p0, enumC1945p0);
            RemoteViews remoteViewsF = C1910d1.f(translationContext, C1909d0.a() + i11);
            q qVar = (q) tVar.f(null, c.f27865b);
            if (qVar != null) {
                C1920h.h(context, remoteViewsF, qVar, C1957u0.K0);
            }
            m8.j jVar = (m8.j) tVar.f(null, d.f27866b);
            if (jVar != null) {
                C1920h.g(context, remoteViewsF, jVar, C1957u0.K0);
            }
            if (i12 >= 33) {
                remoteViewsF.removeAllViews(C1957u0.K0);
            }
            return new RemoteViewsInfo(remoteViewsF, new InsertedViewInfo(C1957u0.K0, 0, i12 >= 33 ? r0.i() : r0.f(z.a(0, r0.f(z.a(sizeSelector, Integer.valueOf(C1957u0.J0))))), 2, null));
        }
        int i13 = f27861b;
        if (i13 * i11 >= C1909d0.h()) {
            throw new IllegalArgumentException(("Index of the root view cannot be more than " + (C1909d0.h() / 4) + ", currently " + i11).toString());
        }
        q qVar2 = (q) tVar.f(null, a.f27863b);
        if (qVar2 == null || (dVar2 = qVar2.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) == null || (objH = h(dVar2, context)) == null) {
            objH = d.e.f64818a;
        }
        m8.j jVar2 = (m8.j) tVar.f(null, b.f27864b);
        if (jVar2 == null || (dVar = jVar2.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) == null || (objH2 = h(dVar, context)) == null) {
            objH2 = d.e.f64818a;
        }
        d.c cVar = d.c.f64817a;
        EnumC1945p0 enumC1945p02 = s.e(objH, cVar) ? EnumC1945p0.MatchParent : EnumC1945p0.Wrap;
        EnumC1945p0 enumC1945p03 = s.e(objH2, cVar) ? EnumC1945p0.MatchParent : EnumC1945p0.Wrap;
        SizeSelector sizeSelectorG = g(enumC1945p02, enumC1945p03);
        Integer num = C1909d0.f().get(sizeSelectorG);
        if (num != null) {
            return new RemoteViewsInfo(C1910d1.f(translationContext, C1909d0.a() + (i13 * i11) + num.intValue()), new InsertedViewInfo(0, 0, r0.f(z.a(0, r0.f(z.a(sizeSelectorG, Integer.valueOf(C1957u0.J0))))), 3, null));
        }
        throw new IllegalStateException("Cannot find root element for size [" + enumC1945p02 + ", " + enumC1945p03 + ']');
    }

    public static final int b() {
        return f27862c;
    }

    public static final InsertedViewInfo c(RemoteViews remoteViews, TranslationContext translationContext, EnumC1951r0 enumC1951r0, int i11, t tVar, Alignment.b bVar, Alignment.c cVar) {
        if (i11 > 10) {
            Log.e("GlanceAppWidget", "Truncated " + enumC1951r0 + " container from " + i11 + " to 10 elements", new IllegalArgumentException(enumC1951r0 + " container cannot have more than 10 elements"));
        }
        int iJ = k.j(i11, 10);
        Integer numJ = j(enumC1951r0, tVar);
        if (numJ == null) {
            ContainerInfo containerInfo = C1909d0.e().get(new ContainerSelector(enumC1951r0, iJ, bVar, cVar, null));
            numJ = containerInfo != null ? Integer.valueOf(containerInfo.getLayoutId()) : null;
            if (numJ == null) {
                throw new IllegalArgumentException("Cannot find container " + enumC1951r0 + " with " + i11 + " children");
            }
        }
        int iIntValue = numJ.intValue();
        Map<Integer, Map<SizeSelector, Integer>> map = C1909d0.c().get(enumC1951r0);
        if (map != null) {
            InsertedViewInfo insertedViewInfoB = InsertedViewInfo.b(e(remoteViews, translationContext, iIntValue, tVar), 0, 0, map, 3, null);
            if (Build.VERSION.SDK_INT >= 33) {
                remoteViews.removeAllViews(insertedViewInfoB.getMainViewId());
            }
            return insertedViewInfoB;
        }
        throw new IllegalArgumentException("Cannot find generated children for " + enumC1951r0);
    }

    public static final InsertedViewInfo d(RemoteViews remoteViews, TranslationContext translationContext, EnumC1951r0 enumC1951r0, t tVar) {
        Integer numJ = j(enumC1951r0, tVar);
        if (numJ != null || (numJ = f27860a.get(enumC1951r0)) != null) {
            return e(remoteViews, translationContext, numJ.intValue(), tVar);
        }
        throw new IllegalArgumentException("Cannot use `insertView` with a container like " + enumC1951r0);
    }

    private static final InsertedViewInfo e(RemoteViews remoteViews, TranslationContext translationContext, int i11, t tVar) {
        r8.d dVar;
        r8.d dVar2;
        int itemPosition = translationContext.getItemPosition();
        Integer numValueOf = null;
        q qVar = (q) tVar.f(null, e.f27867b);
        if (qVar == null || (dVar = qVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) == null) {
            dVar = d.e.f64818a;
        }
        m8.j jVar = (m8.j) tVar.f(null, f.f27868b);
        if (jVar == null || (dVar2 = jVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) == null) {
            dVar2 = d.e.f64818a;
        }
        if (!tVar.e(g.f27869b)) {
            if (translationContext.getIsBackgroundSpecified().getAndSet(true)) {
                throw new IllegalStateException("At most one view can be set as AppWidgetBackground.");
            }
            numValueOf = Integer.valueOf(android.R.id.background);
        }
        Integer num = numValueOf;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 33) {
            int iIntValue = num != null ? num.intValue() : translationContext.v();
            C1910d1.a(remoteViews, translationContext.getParentContext().getMainViewId(), C1939n0.f27858a.a(translationContext.getContext().getPackageName(), i11, iIntValue), itemPosition);
            return new InsertedViewInfo(iIntValue, 0, null, 6, null);
        }
        if (i12 >= 31) {
            d.b bVar = d.b.f64816a;
            return new InsertedViewInfo(C1943o1.a(remoteViews, translationContext, i(remoteViews, translationContext, itemPosition, s.e(dVar, bVar) ? EnumC1945p0.Expand : EnumC1945p0.Wrap, s.e(dVar2, bVar) ? EnumC1945p0.Expand : EnumC1945p0.Wrap), i11, num), 0, null, 6, null);
        }
        Context context = translationContext.getContext();
        EnumC1945p0 enumC1945p0K = k(h(dVar, context));
        EnumC1945p0 enumC1945p0K2 = k(h(dVar2, context));
        int i13 = i(remoteViews, translationContext, itemPosition, enumC1945p0K, enumC1945p0K2);
        EnumC1945p0 enumC1945p0 = EnumC1945p0.Fixed;
        if (enumC1945p0K != enumC1945p0 && enumC1945p0K2 != enumC1945p0) {
            return new InsertedViewInfo(C1943o1.a(remoteViews, translationContext, i13, i11, num), 0, null, 6, null);
        }
        LayoutInfo layoutInfo = C1909d0.d().get(new SizeSelector(enumC1945p0K, enumC1945p0K2));
        if (layoutInfo != null) {
            return new InsertedViewInfo(C1943o1.a(remoteViews, translationContext, C1957u0.G0, i11, num), C1943o1.b(remoteViews, translationContext, i13, layoutInfo.getLayoutId(), null, 8, null), null, 4, null);
        }
        throw new IllegalArgumentException("Could not find complex layout for width=" + enumC1945p0K + ", height=" + enumC1945p0K2);
    }

    public static final boolean f(InsertedViewInfo insertedViewInfo) {
        return insertedViewInfo.getComplexViewId() == -1;
    }

    private static final SizeSelector g(EnumC1945p0 enumC1945p0, EnumC1945p0 enumC1945p02) {
        return new SizeSelector(l(enumC1945p0), l(enumC1945p02));
    }

    public static final r8.d h(r8.d dVar, Context context) {
        if (!(dVar instanceof d.C1016d)) {
            return dVar;
        }
        float dimension = context.getResources().getDimension(((d.C1016d) dVar).a());
        int i11 = (int) dimension;
        return i11 != -2 ? i11 != -1 ? new d.a(l6.i.j(dimension / context.getResources().getDisplayMetrics().density), null) : d.c.f64817a : d.e.f64818a;
    }

    private static final int i(RemoteViews remoteViews, TranslationContext translationContext, int i11, EnumC1945p0 enumC1945p0, EnumC1945p0 enumC1945p02) {
        SizeSelector sizeSelectorG = g(enumC1945p0, enumC1945p02);
        Map<SizeSelector, Integer> map = translationContext.getParentContext().c().get(Integer.valueOf(i11));
        if (map == null) {
            throw new IllegalStateException("Parent doesn't have child position " + i11);
        }
        Integer num = map.get(sizeSelectorG);
        if (num == null) {
            throw new IllegalStateException("No child for position " + i11 + " and size " + enumC1945p0 + " x " + enumC1945p02);
        }
        int iIntValue = num.intValue();
        Collection<Integer> collectionValues = map.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((Number) obj).intValue() != iIntValue) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1943o1.a(remoteViews, translationContext, ((Number) it.next()).intValue(), C1959v0.f28088k3, Integer.valueOf(C1957u0.F0));
        }
        return iIntValue;
    }

    private static final Integer j(EnumC1951r0 enumC1951r0, t tVar) {
        if (Build.VERSION.SDK_INT < 33) {
            return null;
        }
        C1899a c1899a = (C1899a) tVar.f(null, h.f27870b);
        q qVar = (q) tVar.f(null, i.f27871b);
        boolean zE = qVar != null ? s.e(qVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), d.b.f64816a) : false;
        m8.j jVar = (m8.j) tVar.f(null, j.f27872b);
        boolean zE2 = jVar != null ? s.e(jVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), d.b.f64816a) : false;
        if (c1899a != null) {
            LayoutInfo layoutInfo = C1909d0.b().get(new BoxChildSelector(enumC1951r0, c1899a.getAlignment().getHorizontal(), c1899a.getAlignment().getVertical(), null));
            if (layoutInfo != null) {
                return Integer.valueOf(layoutInfo.getLayoutId());
            }
            throw new IllegalArgumentException("Cannot find " + enumC1951r0 + " with alignment " + c1899a.getAlignment());
        }
        if (!zE && !zE2) {
            return null;
        }
        LayoutInfo layoutInfo2 = C1909d0.g().get(new RowColumnChildSelector(enumC1951r0, zE, zE2));
        if (layoutInfo2 != null) {
            return Integer.valueOf(layoutInfo2.getLayoutId());
        }
        throw new IllegalArgumentException("Cannot find " + enumC1951r0 + " with defaultWeight set");
    }

    private static final EnumC1945p0 k(r8.d dVar) {
        if (dVar instanceof d.e) {
            return EnumC1945p0.Wrap;
        }
        if (dVar instanceof d.b) {
            return EnumC1945p0.Expand;
        }
        if (dVar instanceof d.c) {
            return EnumC1945p0.MatchParent;
        }
        if (dVar instanceof d.a ? true : dVar instanceof d.C1016d) {
            return EnumC1945p0.Fixed;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final EnumC1945p0 l(EnumC1945p0 enumC1945p0) {
        return enumC1945p0 == EnumC1945p0.Fixed ? EnumC1945p0.Wrap : enumC1945p0;
    }
}
