package te0;

import android.view.View;
import android.view.ViewTreeObserver;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: MarqueeLongTextView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "Lkotlin/Function0;", "Ll30/j0;", "what", "a", "(Landroid/view/View;Lz30/a;)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: compiled from: MarqueeLongTextView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"te0/i$a", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Ll30/j0;", "onGlobalLayout", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f73693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f73694b;

        a(View view, z30.a<j0> aVar) {
            this.f73693a = view;
            this.f73694b = aVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f73693a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f73694b.invoke();
        }
    }

    public static final void a(View view, z30.a<j0> what) {
        s.i(view, "<this>");
        s.i(what, "what");
        if (view.isLaidOut()) {
            what.invoke();
        } else {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view, what));
        }
    }
}
