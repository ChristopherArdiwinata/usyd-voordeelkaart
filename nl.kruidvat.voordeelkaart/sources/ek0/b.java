package ek0;

import androidx.view.ViewModelProvider;
import androidx.view.d1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import g40.d;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import tj0.DefinitionParameters;

/* JADX INFO: compiled from: KoinViewModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001BC\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000b¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012\"\b\b\u0000\u0010\u000f*\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00028\u0000\"\b\b\u0000\u0010\u000f*\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lek0/b;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Lg40/d;", "Landroidx/lifecycle/d1;", "kClass", "Lxj0/a;", "scope", "Luj0/a;", "qualifier", "Lkotlin/Function0;", "Ltj0/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "params", "<init>", "(Lg40/d;Lxj0/a;Luj0/a;Lz30/a;)V", "T", "modelClass", "", "Lorg/koin/core/scope/ScopeID;", "d", "(Lg40/d;)Ljava/lang/String;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "a", "(Lg40/d;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/d1;", "b", "Lg40/d;", "c", "Lxj0/a;", "Luj0/a;", "e", "Lz30/a;", "koin-core-viewmodel_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d<? extends d1> kClass;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xj0.a scope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final uj0.a qualifier;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.a<DefinitionParameters> params;

    /* JADX WARN: Multi-variable type inference failed */
    public b(d<? extends d1> kClass, xj0.a scope, uj0.a aVar, z30.a<? extends DefinitionParameters> aVar2) {
        s.i(kClass, "kClass");
        s.i(scope, "scope");
        this.kClass = kClass;
        this.scope = scope;
        this.qualifier = aVar;
        this.params = aVar2;
    }

    private final <T extends d1> String d(d<T> modelClass) {
        return modelClass.u() + '-' + ck0.c.a(ck0.b.f13105a);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends d1> T a(d<T> modelClass, CreationExtras extras) {
        s.i(modelClass, "modelClass");
        s.i(extras, "extras");
        a aVar = new a(this.params, extras);
        jj0.a aVar2 = this.scope.get_koin();
        if (!sj0.b.a(aVar2.getOptionRegistry())) {
            return (T) this.scope.m(this.kClass, this.qualifier, aVar);
        }
        String strD = d(modelClass);
        T t11 = (T) aVar2.b(strD, new uj0.d(modelClass), null, fk0.a.a()).m(this.kClass, this.qualifier, aVar);
        t11.i(new c(strD, aVar2));
        return t11;
    }
}
