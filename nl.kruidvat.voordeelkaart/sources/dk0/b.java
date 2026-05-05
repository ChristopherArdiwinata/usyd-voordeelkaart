package dk0;

import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.d1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import g40.d;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import tj0.DefinitionParameters;

/* JADX INFO: compiled from: GetViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ao\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/lifecycle/d1;", "T", "Lg40/d;", "vmClass", "Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "", "key", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extras", "Luj0/a;", "qualifier", "Lxj0/a;", "scope", "Lkotlin/Function0;", "Ltj0/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "b", "(Lg40/d;Landroidx/lifecycle/ViewModelStore;Ljava/lang/String;Landroidx/lifecycle/viewmodel/CreationExtras;Luj0/a;Lxj0/a;Lz30/a;)Landroidx/lifecycle/d1;", "className", "a", "(Luj0/a;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "koin-core-viewmodel_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String a(uj0.a r1, java.lang.String r2, java.lang.String r3) {
        /*
            if (r2 != 0) goto L31
            if (r1 == 0) goto L2f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r1 = r1.getValue()
            r2.append(r1)
            if (r3 == 0) goto L25
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r0 = 95
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto L27
        L25:
            java.lang.String r1 = ""
        L27:
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            return r1
        L2f:
            r1 = 0
            return r1
        L31:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: dk0.b.a(uj0.a, java.lang.String, java.lang.String):java.lang.String");
    }

    public static final <T extends d1> T b(d<T> vmClass, ViewModelStore viewModelStore, String str, CreationExtras extras, uj0.a aVar, xj0.a scope, z30.a<? extends DefinitionParameters> aVar2) {
        s.i(vmClass, "vmClass");
        s.i(viewModelStore, "viewModelStore");
        s.i(extras, "extras");
        s.i(scope, "scope");
        ViewModelProvider viewModelProviderA = ViewModelProvider.INSTANCE.a(viewModelStore, new ek0.b(vmClass, scope, aVar, aVar2), extras);
        String strA = a(aVar, str, ck0.b.f13105a.c(vmClass));
        return strA != null ? (T) viewModelProviderA.c(strA, vmClass) : (T) viewModelProviderA.a(vmClass);
    }

    public static /* synthetic */ d1 c(d dVar, ViewModelStore viewModelStore, String str, CreationExtras creationExtras, uj0.a aVar, xj0.a aVar2, z30.a aVar3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 16) != 0) {
            aVar = null;
        }
        if ((i11 & 64) != 0) {
            aVar3 = null;
        }
        return b(dVar, viewModelStore, str, creationExtras, aVar, aVar2, aVar3);
    }
}
