package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import gk0.y;
import java.util.Map;
import jk0.a;
import jk0.f;
import jk0.l;
import jk0.o;
import jk0.r;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import ve0.c0;
import ve0.e0;

/* JADX INFO: compiled from: FormService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0003\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\nJ6\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0001\u0010\r\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0014\b\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u000b2\b\b\u0001\u0010\r\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/FormService;", "", "", "format", "Lgk0/y;", "Lve0/e0;", "getForms", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "formId", "getFormById", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fields", "url", "Ll30/j0;", "validateStep", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lve0/c0;", "partMap", "multipartValidate", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface FormService {

    /* JADX INFO: compiled from: FormService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getFormById$default(FormService formService, String str, String str2, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFormById");
            }
            if ((i11 & 2) != 0) {
                str2 = "json";
            }
            return formService.getFormById(str, str2, continuation);
        }

        public static /* synthetic */ Object getForms$default(FormService formService, String str, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getForms");
            }
            if ((i11 & 1) != 0) {
                str = "json";
            }
            return formService.getForms(str, continuation);
        }
    }

    @f("forms/{formId}")
    Object getFormById(@s("formId") String str, @t("format") String str2, Continuation<? super y<e0>> continuation);

    @f("forms")
    Object getForms(@t("format") String str, Continuation<? super y<e0>> continuation);

    @o
    @l
    Object multipartValidate(@r Map<String, c0> map, @jk0.y String str, Continuation<? super y<j0>> continuation);

    @o
    Object validateStep(@a Map<String, Object> map, @jk0.y String str, Continuation<? super y<j0>> continuation);
}
