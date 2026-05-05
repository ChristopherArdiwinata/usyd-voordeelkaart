package m3;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"4\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lm3/k1;", "b", "()Lm3/k1;", "Landroid/view/inputmethod/EditorInfo;", "Ll30/j0;", "d", "(Landroid/view/inputmethod/EditorInfo;)V", "Lkotlin/Function1;", "Landroid/view/View;", "Lm3/c1;", "a", "Lz30/l;", "c", "()Lz30/l;", "setInputMethodManagerFactory", "(Lz30/l;)V", "getInputMethodManagerFactory$annotations", "()V", "inputMethodManagerFactory", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static z30.l<? super View, ? extends c1> f49084a = a.f49085b;

    /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.l<View, e1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f49085b = new a();

        a() {
            super(1, e1.class, "<init>", "<init>(Landroid/view/View;)V", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final e1 invoke(View view) {
            return new e1(view);
        }
    }

    public static final k1 b() {
        return new c();
    }

    public static final z30.l<View, c1> c() {
        return f49084a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(EditorInfo editorInfo) {
        if (androidx.emoji2.text.e.k()) {
            androidx.emoji2.text.e.c().x(editorInfo);
        }
    }
}
