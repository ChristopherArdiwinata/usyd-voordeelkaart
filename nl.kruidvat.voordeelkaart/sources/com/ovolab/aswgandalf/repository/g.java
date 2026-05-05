package com.ovolab.aswgandalf.repository;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import gk0.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CachePolicyRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JJ\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/ovolab/aswgandalf/repository/g;", "", "T", "", "url", "Ljava/lang/Class;", "objectClass", "Lcom/google/gson/Gson;", "gson", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "a", "(Ljava/lang/String;Ljava/lang/Class;Lcom/google/gson/Gson;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface g {
    <T> Object a(String str, Class<T> cls, Gson gson, Continuation<? super ResponseApi<T, y<T>>> continuation);
}
