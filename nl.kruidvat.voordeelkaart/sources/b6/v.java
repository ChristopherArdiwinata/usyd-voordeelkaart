package b6;

import b6.b1;
import com.adyen.threeds2.R;
import f70.b2;
import f70.l0;
import f70.w2;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0001\u0012B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JI\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lb6/v;", "", "Lb6/i;", "asyncTypefaceCache", "Lp30/h;", "injectedContext", "<init>", "(Lb6/i;Lp30/h;)V", "Lb6/y0;", "typefaceRequest", "Lb6/l0;", "platformFontLoader", "Lkotlin/Function1;", "Lb6/b1$b;", "Ll30/j0;", "onAsyncCompletion", "createDefaultTypeface", "Lb6/b1;", "a", "(Lb6/y0;Lb6/l0;Lz30/l;Lz30/l;)Lb6/b1;", "Lb6/i;", "Lf70/o0;", "b", "Lf70/o0;", "asyncLoadScope", "c", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9790d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final y f9791e = new y();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f70.l0 f9792f = new c(f70.l0.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i asyncTypefaceCache;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private f70.o0 asyncLoadScope;

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$resolve$1", f = "FontListFontFamilyTypefaceAdapter.kt", l = {159}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f9796b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(h hVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9796b = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f9796b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f9795a;
            if (i11 == 0) {
                l30.v.b(obj);
                h hVar = this.f9796b;
                this.f9795a = 1;
                if (hVar.d(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    public v(i iVar, p30.h hVar) {
        this.asyncTypefaceCache = iVar;
        this.asyncLoadScope = f70.p0.a(f9792f.plus(f6.p.a()).plus(hVar).plus(w2.a((b2) hVar.get(b2.INSTANCE))));
    }

    public b1 a(TypefaceRequest typefaceRequest, l0 platformFontLoader, z30.l<? super b1.b, l30.j0> onAsyncCompletion, z30.l<? super TypefaceRequest, ? extends Object> createDefaultTypeface) {
        if (!(typefaceRequest.getFontFamily() instanceof FontListFontFamily)) {
            return null;
        }
        l30.s sVarB = w.b(f9791e.a(((FontListFontFamily) typefaceRequest.getFontFamily()).g(), typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()), typefaceRequest, this.asyncTypefaceCache, platformFontLoader, createDefaultTypeface);
        List list = (List) sVarB.a();
        Object objB = sVarB.b();
        if (list == null) {
            return new b1.b(objB, false, 2, null);
        }
        h hVar = new h(list, objB, typefaceRequest, this.asyncTypefaceCache, onAsyncCompletion, platformFontLoader);
        f70.k.d(this.asyncLoadScope, null, f70.q0.UNDISPATCHED, new b(hVar, null), 1, null);
        return new b1.a(hVar);
    }

    public /* synthetic */ v(i iVar, p30.h hVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new i() : iVar, (i11 & 2) != 0 ? p30.i.f60821a : hVar);
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"b6/v$c", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends p30.a implements f70.l0 {
        public c(l0.Companion companion) {
            super(companion);
        }

        @Override // f70.l0
        public void handleException(p30.h context, Throwable exception) {
        }
    }
}
