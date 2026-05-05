package yj;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import l30.j0;
import ol.d0;
import vj.PayToComponentState;
import z30.l;
import zj.PayToInputData;
import zj.PayToOutputData;

/* JADX INFO: compiled from: PayToDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lyj/c;", "Lnf/e;", "Lvj/b;", "Lol/d0;", "", "Lzj/b;", "Q", "()Ljava/util/List;", "Lkotlin/Function1;", "Lzj/c;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "Lzj/e;", "b", "()Lzj/e;", "outputData", "payto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c extends nf.e<PayToComponentState>, d0 {
    List<zj.b> Q();

    void a(l<? super PayToInputData, j0> update);

    PayToOutputData b();
}
