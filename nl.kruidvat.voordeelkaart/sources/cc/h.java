package cc;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import cc.j;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lc.Options;
import sc.h0;
import wb.s;
import wb.v;

/* JADX INFO: compiled from: DrawableFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcc/h;", "Lcc/j;", "Landroid/graphics/drawable/Drawable;", "data", "Llc/m;", "options", "<init>", "(Landroid/graphics/drawable/Drawable;Llc/m;)V", "Lcc/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", "b", "Llc/m;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Drawable data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: compiled from: DrawableFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcc/h$a;", "Lcc/j$a;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "data", "Llc/m;", "options", "Lwb/s;", "imageLoader", "Lcc/j;", "b", "(Landroid/graphics/drawable/Drawable;Llc/m;Lwb/s;)Lcc/j;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements j.a<Drawable> {
        @Override // cc.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(Drawable data, Options options, s imageLoader) {
            return new h(data, options);
        }
    }

    public h(Drawable drawable, Options options) {
        this.data = drawable;
        this.options = options;
    }

    @Override // cc.j
    public Object a(Continuation<? super i> continuation) {
        Drawable bitmapDrawable;
        boolean zJ = h0.j(this.data);
        if (zJ) {
            bitmapDrawable = new BitmapDrawable(this.options.getContext().getResources(), sc.h.f68803a.a(this.data, lc.h.g(this.options), this.options.getSize(), this.options.getScale(), this.options.getPrecision() == mc.c.INEXACT));
        } else {
            bitmapDrawable = this.data;
        }
        return new ImageFetchResult(v.c(bitmapDrawable), zJ, ac.h.MEMORY);
    }
}
