package ud;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import of.ButtonComponentParams;
import ol.b0;
import ol.d0;
import ol.g;
import rd.BacsDirectDebitComponentState;
import vd.BacsDirectDebitInputData;
import vd.BacsDirectDebitOutputData;
import z30.l;

/* JADX INFO: compiled from: BacsDirectDebitDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005J#\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lud/b;", "Lnf/e;", "Lrd/b;", "Lol/d0;", "Lol/g;", "Lol/b0;", "Lkotlin/Function1;", "Lvd/a;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "", "t", "()Z", "Lof/e;", "e", "()Lof/e;", "componentParams", "Lvd/b;", "b", "()Lvd/b;", "outputData", "Li70/g;", "c", "()Li70/g;", "outputDataFlow", "bacs_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b extends nf.e<BacsDirectDebitComponentState>, d0, g, b0 {
    void a(l<? super BacsDirectDebitInputData, j0> update);

    BacsDirectDebitOutputData b();

    i70.g<BacsDirectDebitOutputData> c();

    @Override // nf.b
    ButtonComponentParams e();

    boolean t();
}
