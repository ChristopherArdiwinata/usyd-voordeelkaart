package com.ovolab.asw.consumer2.network.network.ext;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.ovolab.asw.consumer2.network.model.error.ApiError;
import gk0.y;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.e0;
import x60.r;

/* JADX INFO: compiled from: ResponseExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"T", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "getErrorBody", "(Lgk0/y;)Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ResponseExtKt {
    public static final <T> ApiError getErrorBody(y<T> yVar) {
        String strA;
        s.i(yVar, "<this>");
        try {
            Gson gson = new Gson();
            e0 e0VarE = yVar.e();
            return (ApiError) gson.fromJson((e0VarE == null || (strA = e0VarE.A()) == null) ? null : r.m1(strA).toString(), (Class) ApiError.class);
        } catch (Exception unused) {
            return null;
        }
    }
}
