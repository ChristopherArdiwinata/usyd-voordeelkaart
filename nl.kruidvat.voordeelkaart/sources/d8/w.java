package d8;

import android.graphics.Bitmap;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d8.t;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import n8.SemanticsModifier;

/* JADX INFO: compiled from: Image.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aD\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"", "resId", "Ld8/x;", "b", "(I)Ld8/x;", "Landroid/graphics/Bitmap;", "bitmap", "c", "(Landroid/graphics/Bitmap;)Ld8/x;", "Ld8/n;", "", "d", "(Ld8/n;)Z", "provider", "", "contentDescription", "Ld8/t;", "modifier", "Lm8/e;", "contentScale", "Ld8/g;", "colorFilter", "Ll30/j0;", "a", "(Ld8/x;Ljava/lang/String;Ld8/t;ILd8/g;Lz3/q;II)V", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {

    /* JADX INFO: compiled from: Image.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.a<EmittableImage> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f23439b = new a();

        a() {
            super(0, EmittableImage.class, "<init>", "<init>()V", 0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final EmittableImage invoke() {
            return new EmittableImage();
        }
    }

    /* JADX INFO: compiled from: Image.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld8/n;", "Ld8/x;", "it", "Ll30/j0;", "a", "(Ld8/n;Ld8/x;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.p<EmittableImage, x, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f23440b = new b();

        b() {
            super(2);
        }

        public final void a(EmittableImage emittableImage, x xVar) {
            emittableImage.h(xVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(EmittableImage emittableImage, x xVar) {
            a(emittableImage, xVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Image.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld8/n;", "Ld8/t;", "it", "Ll30/j0;", "a", "(Ld8/n;Ld8/t;)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.p<EmittableImage, t, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f23441b = new c();

        c() {
            super(2);
        }

        public final void a(EmittableImage emittableImage, t tVar) {
            emittableImage.e(tVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(EmittableImage emittableImage, t tVar) {
            a(emittableImage, tVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Image.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld8/n;", "Lm8/e;", "it", "Ll30/j0;", "a", "(Ld8/n;I)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.p<EmittableImage, m8.e, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f23442b = new d();

        d() {
            super(2);
        }

        public final void a(EmittableImage emittableImage, int i11) {
            emittableImage.g(i11);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(EmittableImage emittableImage, m8.e eVar) {
            a(emittableImage, eVar.getValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Image.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld8/n;", "Ld8/g;", "it", "Ll30/j0;", "a", "(Ld8/n;Ld8/g;)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.p<EmittableImage, d8.g, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f23443b = new e();

        e() {
            super(2);
        }

        public final void a(EmittableImage emittableImage, d8.g gVar) {
            emittableImage.f(gVar != null ? gVar.getColorFilterParams() : null);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(EmittableImage emittableImage, d8.g gVar) {
            a(emittableImage, gVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Image.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x f23444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f23445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ t f23446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f23447e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d8.g f23448f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f23449g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f23450h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(x xVar, String str, t tVar, int i11, d8.g gVar, int i12, int i13) {
            super(2);
            this.f23444b = xVar;
            this.f23445c = str;
            this.f23446d = tVar;
            this.f23447e = i11;
            this.f23448f = gVar;
            this.f23449g = i12;
            this.f23450h = i13;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            w.a(this.f23444b, this.f23445c, this.f23446d, this.f23447e, this.f23448f, interfaceC3901q, this.f23449g | 1, this.f23450h);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Image.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln8/g;", "Ll30/j0;", "a", "(Ln8/g;)V"}, k = 3, mv = {1, 8, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.l<n8.g, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23451b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str) {
            super(1);
            this.f23451b = str;
        }

        public final void a(n8.g gVar) {
            n8.e.a(gVar, this.f23451b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(n8.g gVar) {
            a(gVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class h extends kotlin.jvm.internal.u implements z30.p<SemanticsModifier, t.b, SemanticsModifier> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f23452b = new h();

        public h() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SemanticsModifier invoke(SemanticsModifier semanticsModifier, t.b bVar) {
            return bVar instanceof SemanticsModifier ? bVar : semanticsModifier;
        }
    }

    public static final void a(x xVar, String str, t tVar, int i11, d8.g gVar, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        int i14;
        t tVarA;
        t tVar2;
        int i15;
        d8.g gVar2 = gVar;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(491792371);
        if ((i13 & 1) != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            int i16 = i12 & 8;
            i14 = (interfaceC3901qJ.X(xVar) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        int i17 = i13 & 4;
        if (i17 != 0) {
            i14 |= 384;
        } else if ((i12 & 384) == 0) {
            i14 |= interfaceC3901qJ.X(tVar) ? 256 : 128;
        }
        int i18 = i13 & 8;
        if (i18 != 0) {
            i14 |= 3072;
        } else if ((i12 & 3072) == 0) {
            i14 |= interfaceC3901qJ.d(i11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        int i19 = i13 & 16;
        if (i19 != 0) {
            i14 |= 24576;
        } else if ((i12 & 24576) == 0) {
            int i21 = 32768 & i12;
            i14 |= interfaceC3901qJ.X(gVar2) ? 16384 : 8192;
        }
        if ((i14 & 9363) == 9362 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
            tVar2 = tVar;
            i15 = i11;
        } else {
            t tVar3 = i17 != 0 ? t.INSTANCE : tVar;
            int iC = i18 != 0 ? m8.e.INSTANCE.c() : i11;
            if (i19 != 0) {
                gVar2 = null;
            }
            if (C3804c0.m()) {
                C3804c0.q(491792371, i14, -1, "androidx.glance.Image (Image.kt:153)");
            }
            interfaceC3901qJ.D(135631275);
            if (str != null) {
                interfaceC3901qJ.D(135633130);
                boolean zX = interfaceC3901qJ.X(str);
                Object objE = interfaceC3901qJ.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new g(str);
                    interfaceC3901qJ.w(objE);
                }
                interfaceC3901qJ.W();
                tVarA = n8.c.a(tVar3, (z30.l) objE);
            } else {
                tVarA = tVar3;
            }
            interfaceC3901qJ.W();
            a aVar = a.f23439b;
            interfaceC3901qJ.D(-1115894518);
            interfaceC3901qJ.D(1886828752);
            if (!(interfaceC3901qJ.l() instanceof d8.b)) {
                C3873m.d();
            }
            interfaceC3901qJ.n();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(new u(aVar));
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, xVar, b.f23440b);
            C3970z5.i(interfaceC3901qC, tVarA, c.f23441b);
            C3970z5.i(interfaceC3901qC, m8.e.d(iC), d.f23442b);
            C3970z5.i(interfaceC3901qC, gVar2, e.f23443b);
            interfaceC3901qJ.y();
            interfaceC3901qJ.W();
            interfaceC3901qJ.W();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            tVar2 = tVar3;
            i15 = iC;
        }
        d8.g gVar3 = gVar2;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new f(xVar, str, tVar2, i15, gVar3, i12, i13));
        }
    }

    public static final x b(int i11) {
        return new AndroidResourceImageProvider(i11);
    }

    public static final x c(Bitmap bitmap) {
        return new BitmapImageProvider(bitmap);
    }

    public static final boolean d(EmittableImage emittableImage) {
        List list;
        String str = null;
        SemanticsModifier semanticsModifier = (SemanticsModifier) emittableImage.getModifier().f(null, h.f23452b);
        n8.a configuration = semanticsModifier != null ? semanticsModifier.getConfiguration() : null;
        if (configuration != null && (list = (List) configuration.c(n8.d.f51544a.a())) != null) {
            str = (String) list.get(0);
        }
        return str == null || str.length() == 0;
    }
}
