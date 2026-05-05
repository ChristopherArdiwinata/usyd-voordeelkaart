package q8;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d8.t;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;

/* JADX INFO: compiled from: Text.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "text", "Ld8/t;", "modifier", "Lq8/i;", "style", "", "maxLines", "Ll30/j0;", "a", "(Ljava/lang/String;Ld8/t;Lq8/i;ILz3/q;II)V", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: compiled from: Text.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends p implements z30.a<EmittableText> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f62575b = new a();

        a() {
            super(0, EmittableText.class, "<init>", "<init>()V", 0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final EmittableText invoke() {
            return new EmittableText();
        }
    }

    /* JADX INFO: compiled from: Text.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lq8/a;", "", "it", "Ll30/j0;", "a", "(Lq8/a;Ljava/lang/String;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements z30.p<EmittableText, String, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f62576b = new b();

        b() {
            super(2);
        }

        public final void a(EmittableText emittableText, String str) {
            emittableText.h(str);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(EmittableText emittableText, String str) {
            a(emittableText, str);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Text.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lq8/a;", "Ld8/t;", "it", "Ll30/j0;", "a", "(Lq8/a;Ld8/t;)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends u implements z30.p<EmittableText, t, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f62577b = new c();

        c() {
            super(2);
        }

        public final void a(EmittableText emittableText, t tVar) {
            emittableText.e(tVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(EmittableText emittableText, t tVar) {
            a(emittableText, tVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Text.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lq8/a;", "Lq8/i;", "it", "Ll30/j0;", "a", "(Lq8/a;Lq8/i;)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends u implements z30.p<EmittableText, TextStyle, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f62578b = new d();

        d() {
            super(2);
        }

        public final void a(EmittableText emittableText, TextStyle textStyle) {
            emittableText.g(textStyle);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(EmittableText emittableText, TextStyle textStyle) {
            a(emittableText, textStyle);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Text.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lq8/a;", "", "it", "Ll30/j0;", "a", "(Lq8/a;I)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends u implements z30.p<EmittableText, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f62579b = new e();

        e() {
            super(2);
        }

        public final void a(EmittableText emittableText, int i11) {
            emittableText.f(i11);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(EmittableText emittableText, Integer num) {
            a(emittableText, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Text.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f62580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t f62581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextStyle f62582d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f62583e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f62584f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f62585g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, t tVar, TextStyle textStyle, int i11, int i12, int i13) {
            super(2);
            this.f62580b = str;
            this.f62581c = tVar;
            this.f62582d = textStyle;
            this.f62583e = i11;
            this.f62584f = i12;
            this.f62585g = i13;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            h.a(this.f62580b, this.f62581c, this.f62582d, this.f62583e, interfaceC3901q, this.f62584f | 1, this.f62585g);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public static final void a(String str, t tVar, TextStyle textStyle, int i11, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        int i14;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-192911377);
        if ((i13 & 1) != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i14 = (interfaceC3901qJ.X(str) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        int i15 = i13 & 2;
        if (i15 != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.X(tVar) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= ((i13 & 4) == 0 && interfaceC3901qJ.X(textStyle)) ? 256 : 128;
        }
        int i16 = i13 & 8;
        if (i16 != 0) {
            i14 |= 3072;
        } else if ((i12 & 3072) == 0) {
            i14 |= interfaceC3901qJ.d(i11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i14 & 1171) == 1170 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            interfaceC3901qJ.H();
            if ((i12 & 1) == 0 || interfaceC3901qJ.P()) {
                if (i15 != 0) {
                    tVar = t.INSTANCE;
                }
                if ((i13 & 4) != 0) {
                    textStyle = g.f62571a.b();
                    i14 &= -897;
                }
                if (i16 != 0) {
                    i11 = Integer.MAX_VALUE;
                }
            } else {
                interfaceC3901qJ.N();
                if ((i13 & 4) != 0) {
                    i14 &= -897;
                }
            }
            interfaceC3901qJ.z();
            if (C3804c0.m()) {
                C3804c0.q(-192911377, i14, -1, "androidx.glance.text.Text (Text.kt:43)");
            }
            a aVar = a.f62575b;
            interfaceC3901qJ.D(-1115894518);
            interfaceC3901qJ.D(1886828752);
            if (!(interfaceC3901qJ.l() instanceof d8.b)) {
                C3873m.d();
            }
            interfaceC3901qJ.n();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(new d8.u(aVar));
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, str, b.f62576b);
            C3970z5.i(interfaceC3901qC, tVar, c.f62577b);
            C3970z5.i(interfaceC3901qC, textStyle, d.f62578b);
            e eVar = e.f62579b;
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(i11))) {
                interfaceC3901qC.w(Integer.valueOf(i11));
                interfaceC3901qC.f(Integer.valueOf(i11), eVar);
            }
            interfaceC3901qJ.y();
            interfaceC3901qJ.W();
            interfaceC3901qJ.W();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        t tVar2 = tVar;
        TextStyle textStyle2 = textStyle;
        int i17 = i11;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new f(str, tVar2, textStyle2, i17, i12, i13));
        }
    }
}
