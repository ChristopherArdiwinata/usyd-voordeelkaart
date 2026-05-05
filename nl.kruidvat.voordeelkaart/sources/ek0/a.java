package ek0;

import androidx.view.s0;
import androidx.view.v0;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import g40.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import tj0.DefinitionParameters;

/* JADX INFO: compiled from: AndroidParametersHolder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lek0/a;", "Ltj0/a;", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersDefinition;", "initialValues", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "<init>", "(Lz30/a;Landroidx/lifecycle/viewmodel/CreationExtras;)V", "T", "Lg40/d;", "clazz", "e", "(Lg40/d;)Ljava/lang/Object;", "d", "Landroidx/lifecycle/viewmodel/CreationExtras;", "koin-core-viewmodel_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends DefinitionParameters {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final CreationExtras extras;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(z30.a<? extends DefinitionParameters> aVar, CreationExtras extras) {
        DefinitionParameters definitionParametersInvoke;
        List<Object> listF;
        List listN1;
        s.i(extras, "extras");
        super((aVar == null || (definitionParametersInvoke = aVar.invoke()) == null || (listF = definitionParametersInvoke.f()) == null || (listN1 = u.n1(listF)) == null) ? new ArrayList() : listN1, null, 2, null);
        this.extras = extras;
    }

    @Override // tj0.DefinitionParameters
    public <T> T e(d<?> clazz) {
        s.i(clazz, "clazz");
        return s.e(clazz, o0.c(s0.class)) ? (T) v0.a(this.extras) : (T) super.e(clazz);
    }
}
