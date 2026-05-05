package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AppCompatTextClassifierHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private TextView f3714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f3715b;

    /* JADX INFO: compiled from: AppCompatTextClassifierHelper.java */
    private static final class a {
        @NonNull
        static TextClassifier a(@NonNull TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    v(@NonNull TextView textView) {
        this.f3714a = (TextView) n7.g.g(textView);
    }

    @NonNull
    public TextClassifier a() {
        TextClassifier textClassifier = this.f3715b;
        return textClassifier == null ? a.a(this.f3714a) : textClassifier;
    }

    public void b(TextClassifier textClassifier) {
        this.f3715b = textClassifier;
    }
}
