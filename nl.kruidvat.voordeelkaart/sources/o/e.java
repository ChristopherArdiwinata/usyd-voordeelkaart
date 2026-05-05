package o;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class e extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f55405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ URLSpan f55406b;

    public e(j jVar, Context context, URLSpan uRLSpan) {
        this.f55405a = context;
        this.f55406b = uRLSpan;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        c.b.m(this.f55405a, this.f55406b.getURL());
    }
}
