package b6;

import android.content.Context;
import android.graphics.Typeface;
import com.adyen.threeds2.R;
import d7.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AndroidFontLoader.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lb6/t0;", "Landroid/content/Context;", "context", "Landroid/graphics/Typeface;", "c", "(Lb6/t0;Landroid/content/Context;)Landroid/graphics/Typeface;", "d", "(Lb6/t0;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: AndroidFontLoader.android.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"b6/c$a", "Ld7/h$e;", "Landroid/graphics/Typeface;", "typeface", "Ll30/j0;", "g", "(Landroid/graphics/Typeface;)V", "", "reason", "f", "(I)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<Typeface> f9692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ResourceFont f9693b;

        /* JADX WARN: Multi-variable type inference failed */
        a(f70.n<? super Typeface> nVar, ResourceFont resourceFont) {
            this.f9692a = nVar;
            this.f9693b = resourceFont;
        }

        @Override // d7.h.e
        public void f(int reason) {
            this.f9692a.G(new IllegalStateException("Unable to load font " + this.f9693b + " (reason=" + reason + ')'));
        }

        @Override // d7.h.e
        public void g(Typeface typeface) {
            this.f9692a.resumeWith(l30.u.b(typeface));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface c(ResourceFont resourceFont, Context context) {
        Typeface typefaceH = d7.h.h(context, resourceFont.getResId());
        kotlin.jvm.internal.s.f(typefaceH);
        return typefaceH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(ResourceFont resourceFont, Context context, Continuation<? super Typeface> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        d7.h.j(context, resourceFont.getResId(), new a(pVar, resourceFont), null);
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }
}
