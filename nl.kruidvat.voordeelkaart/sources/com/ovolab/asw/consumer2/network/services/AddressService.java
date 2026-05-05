package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.address.AddressList;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestion;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestionCitiesResponse;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestionDistrictsResponse;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestionNeighborhoodsResponse;
import gk0.y;
import java.util.Map;
import jk0.a;
import jk0.b;
import jk0.f;
import jk0.n;
import jk0.o;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: AddressService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J@\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\f\u001a\u00020\u0003H§@¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\f\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0010\u0010\u000fJ4\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\b\b\u0001\u0010\u0011\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0018\u0010\u0017JJ\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\f\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\b2\b\b\u0001\u0010\u001b\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001d\u0010\u001eJ*\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\b2\b\b\u0001\u0010\u001f\u001a\u00020\u00032\b\b\u0001\u0010\u001b\u001a\u00020\u0003H§@¢\u0006\u0004\b!\u0010\u000fJ4\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\b2\b\b\u0001\u0010\u001f\u001a\u00020\u00032\b\b\u0001\u0010\u001b\u001a\u00020\u00032\b\b\u0001\u0010\"\u001a\u00020\u0003H§@¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/AddressService;", "", "", "", "fieldsBody", "userId", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "addAddress", "(Ljava/util/Map;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addressId", "Ll30/j0;", "deleteAddress", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAddress", "address", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestion;", "getAddressSuggestion", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressList;", "getBillingAddresses", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getShippingAddresses", "updateAddress", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "country", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionCitiesResponse;", "getCitiesSuggestion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "city", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionDistrictsResponse;", "getDistrictsSuggestion", "district", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionNeighborhoodsResponse;", "getNeighborhoodsSuggestion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface AddressService {
    @o("users/{userId}/addresses")
    Object addAddress(@a Map<String, Object> map, @s("userId") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Address>> continuation);

    @b("users/{userId}/addresses/{addressId}")
    Object deleteAddress(@s("userId") String str, @s("addressId") String str2, Continuation<? super y<j0>> continuation);

    @f("users/{userId}/addresses/{addressId}")
    Object getAddress(@s("userId") String str, @s("addressId") String str2, Continuation<? super y<Address>> continuation);

    @o("users/{userId}/addresses/verification")
    Object getAddressSuggestion(@a Address address, @s("userId") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<AddressSuggestion>> continuation);

    @f("users/{userId}/addresses/billing")
    Object getBillingAddresses(@s("userId") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<AddressList>> continuation);

    @f("/api/addresses/suggestion/cities")
    Object getCitiesSuggestion(@t("country") String str, Continuation<? super y<AddressSuggestionCitiesResponse>> continuation);

    @f("/api/addresses/suggestion/districts")
    Object getDistrictsSuggestion(@t("city") String str, @t("country") String str2, Continuation<? super y<AddressSuggestionDistrictsResponse>> continuation);

    @f("/api/addresses/suggestion/neighborhoods")
    Object getNeighborhoodsSuggestion(@t("city") String str, @t("country") String str2, @t("district") String str3, Continuation<? super y<AddressSuggestionNeighborhoodsResponse>> continuation);

    @f("users/{userId}/addresses")
    Object getShippingAddresses(@s("userId") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<AddressList>> continuation);

    @n("users/{userId}/addresses/{addressId}")
    Object updateAddress(@a Map<String, Object> map, @s("userId") String str, @s("addressId") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<j0>> continuation);
}
