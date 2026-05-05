package wc;

import com.adyen.threeds2.R;
import i70.g;
import kotlin.Metadata;
import l30.j0;
import ol.d0;
import tc.ACHDirectDebitComponentState;
import xc.ACHDirectDebitInputData;
import xc.ACHDirectDebitOutputData;
import z30.l;

/* JADX INFO: compiled from: ACHDirectDebitDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004J#\u0010\t\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lwc/b;", "Lnf/e;", "Ltc/c;", "Lol/d0;", "Lol/a;", "Lkotlin/Function1;", "Lxc/c;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "Lxc/d;", "b", "()Lxc/d;", "outputData", "Li70/g;", "c", "()Li70/g;", "outputDataFlow", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b extends nf.e<ACHDirectDebitComponentState>, d0, ol.a {
    void a(l<? super ACHDirectDebitInputData, j0> update);

    ACHDirectDebitOutputData b();

    g<ACHDirectDebitOutputData> c();
}
