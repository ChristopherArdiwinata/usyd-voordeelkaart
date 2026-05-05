package qk;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import nf.e;
import nk.SepaComponentState;
import ol.b0;
import ol.d0;
import ol.g;
import rk.SepaInputData;
import z30.l;

/* JADX INFO: compiled from: SepaDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005J#\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H&¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lqk/c;", "Lnf/e;", "Lnk/f;", "Lol/d0;", "Lol/g;", "Lol/b0;", "Lkotlin/Function1;", "Lrk/b;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "Lrk/c;", "b", "()Lrk/c;", "outputData", "sepa_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c extends e<SepaComponentState>, d0, g, b0 {
    void a(l<? super SepaInputData, j0> update);

    rk.c b();
}
