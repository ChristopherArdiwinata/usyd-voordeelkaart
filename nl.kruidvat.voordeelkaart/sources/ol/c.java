package ol;

import com.adyen.threeds2.R;
import df.LookupAddress;
import f70.o0;
import java.util.List;
import kotlin.Metadata;
import of.AddressInputModel;

/* JADX INFO: compiled from: AddressLookupDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\nH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H&¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u0006H&¢\u0006\u0004\b!\u0010\u001fR\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010)¨\u0006/"}, d2 = {"Lol/c;", "", "Lf70/o0;", "coroutineScope", "Lof/a;", "addressInputModel", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lf70/o0;Lof/a;)V", "", "Ldf/n;", "options", "v", "(Ljava/util/List;)V", "Ldf/f;", "addressLookupResult", "u", "(Ldf/f;)V", "Ldf/e;", "addressLookupCallback", "n", "(Ldf/e;)V", "", "query", "A", "(Ljava/lang/String;)V", "lookupAddress", "", "h", "(Ldf/n;)Z", "Y", "()V", m20.a.f49005b, "clear", "Lol/a;", "B", "()Lol/a;", "addressDelegate", "Li70/g;", "Lpl/e;", "W", "()Li70/g;", "addressLookupStateFlow", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "addressLookupSubmitFlow", "E", "addressLookupErrorPopupFlow", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c {
    void A(String query);

    a B();

    i70.g<String> E();

    i70.g<AddressInputModel> H();

    void L(o0 coroutineScope, AddressInputModel addressInputModel);

    void S();

    i70.g<pl.e> W();

    void Y();

    void clear();

    boolean h(LookupAddress lookupAddress);

    void n(df.e addressLookupCallback);

    void u(df.f addressLookupResult);

    void v(List<LookupAddress> options);
}
