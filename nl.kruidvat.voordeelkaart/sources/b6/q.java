package b6;

import b6.m;
import com.adyen.threeds2.R;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FontFamilyResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010*¨\u0006,"}, d2 = {"Lb6/q;", "Lb6/m$b;", "Lb6/l0;", "platformFontLoader", "Lb6/o0;", "platformResolveInterceptor", "Lb6/a1;", "typefaceRequestCache", "Lb6/v;", "fontListFontFamilyTypefaceAdapter", "Lb6/k0;", "platformFamilyTypefaceAdapter", "<init>", "(Lb6/l0;Lb6/o0;Lb6/a1;Lb6/v;Lb6/k0;)V", "Lb6/y0;", "typefaceRequest", "Lz3/t5;", "", "f", "(Lb6/y0;)Lz3/t5;", "Lb6/m;", "fontFamily", "Lb6/e0;", "fontWeight", "Lb6/z;", "fontStyle", "Lb6/a0;", "fontSynthesis", "a", "(Lb6/m;Lb6/e0;II)Lz3/t5;", "Lb6/l0;", "getPlatformFontLoader$ui_text", "()Lb6/l0;", "b", "Lb6/o0;", "c", "Lb6/a1;", "d", "Lb6/v;", "e", "Lb6/k0;", "Lkotlin/Function1;", "Lz30/l;", "createDefaultTypeface", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q implements m.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l0 platformFontLoader;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 platformResolveInterceptor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a1 typefaceRequestCache;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final v fontListFontFamilyTypefaceAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k0 platformFamilyTypefaceAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final z30.l<TypefaceRequest, Object> createDefaultTypeface;

    public q(l0 l0Var, o0 o0Var, a1 a1Var, v vVar, k0 k0Var) {
        this.platformFontLoader = l0Var;
        this.platformResolveInterceptor = o0Var;
        this.typefaceRequestCache = a1Var;
        this.fontListFontFamilyTypefaceAdapter = vVar;
        this.platformFamilyTypefaceAdapter = k0Var;
        this.createDefaultTypeface = new z30.l() { // from class: b6.o
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q.e(this.f9769a, (TypefaceRequest) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(q qVar, TypefaceRequest typefaceRequest) {
        return qVar.f(TypefaceRequest.b(typefaceRequest, null, null, 0, 0, null, 30, null)).getValue();
    }

    private final InterfaceC3928t5<Object> f(final TypefaceRequest typefaceRequest) {
        return this.typefaceRequestCache.b(typefaceRequest, new z30.l() { // from class: b6.p
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q.g(this.f9773a, typefaceRequest, (z30.l) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b1 g(q qVar, TypefaceRequest typefaceRequest, z30.l lVar) {
        b1 b1VarA = qVar.fontListFontFamilyTypefaceAdapter.a(typefaceRequest, qVar.platformFontLoader, lVar, qVar.createDefaultTypeface);
        if (b1VarA != null) {
            return b1VarA;
        }
        b1 b1VarA2 = qVar.platformFamilyTypefaceAdapter.a(typefaceRequest, qVar.platformFontLoader, lVar, qVar.createDefaultTypeface);
        if (b1VarA2 != null) {
            return b1VarA2;
        }
        throw new IllegalStateException("Could not load font");
    }

    @Override // b6.m.b
    public InterfaceC3928t5<Object> a(m fontFamily, FontWeight fontWeight, int fontStyle, int fontSynthesis) {
        return f(new TypefaceRequest(this.platformResolveInterceptor.c(fontFamily), this.platformResolveInterceptor.b(fontWeight), this.platformResolveInterceptor.a(fontStyle), this.platformResolveInterceptor.d(fontSynthesis), this.platformFontLoader.getCacheKey(), null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q(l0 l0Var, o0 o0Var, a1 a1Var, v vVar, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(l0Var, (i11 & 2) != 0 ? o0.INSTANCE.a() : o0Var, (i11 & 4) != 0 ? r.b() : a1Var, (i11 & 8) != 0 ? new v(r.a(), null, 2, 0 == true ? 1 : 0) : vVar, (i11 & 16) != 0 ? new k0() : k0Var);
    }
}
