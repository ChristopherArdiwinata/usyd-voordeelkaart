package di;

import ai.MBWayComponentState;
import com.adyen.threeds2.R;
import ei.MBWayInputData;
import java.util.List;
import kotlin.Metadata;
import l30.j0;
import nf.e;
import ol.b0;
import ol.d0;
import ol.g;
import pl.CountryModel;
import z30.l;

/* JADX INFO: compiled from: MBWayDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH&¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Ldi/b;", "Lnf/e;", "Lai/b;", "Lol/d0;", "Lol/g;", "Lol/b0;", "", "Lpl/h;", "j", "()Ljava/util/List;", "i", "()Lpl/h;", "Lkotlin/Function1;", "Lei/a;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "Lei/b;", "b", "()Lei/b;", "outputData", "mbway_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b extends e<MBWayComponentState>, d0, g, b0 {
    void a(l<? super MBWayInputData, j0> update);

    ei.b b();

    CountryModel i();

    List<CountryModel> j();
}
