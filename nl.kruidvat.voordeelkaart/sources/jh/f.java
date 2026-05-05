package jh;

import com.adyen.threeds2.R;
import gh.GooglePayButtonParameters;
import gh.GooglePayComponentState;
import kh.GooglePayComponentParams;
import kh.GooglePayOutputData;
import kotlin.Metadata;
import ol.d0;
import sr.j;

/* JADX INFO: compiled from: GooglePayDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00170\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u001a"}, d2 = {"Ljh/f;", "Lnf/e;", "Lgh/h;", "Lol/d0;", "Lol/g;", "Lgh/c;", "O", "()Lgh/c;", "Lvr/a;", "Ltr/i;", "paymentDataTaskResult", "Ll30/j0;", m20.a.f49006c, "(Lvr/a;)V", "Lkh/a;", "e", "()Lkh/a;", "componentParams", "Li70/g;", "Lkh/c;", "c", "()Li70/g;", "outputDataFlow", "Lsr/j;", "s", "payEventFlow", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface f extends nf.e<GooglePayComponentState>, d0, ol.g {
    void D(vr.a<tr.i> paymentDataTaskResult);

    GooglePayButtonParameters O();

    i70.g<GooglePayOutputData> c();

    @Override // nf.b
    GooglePayComponentParams e();

    i70.g<j<tr.i>> s();
}
