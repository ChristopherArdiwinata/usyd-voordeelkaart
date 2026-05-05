package com.ovolab.asw.consumer2.network.network.controller;

import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.services.CartService;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import gk0.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: CartController.kt */
/* JADX INFO: loaded from: classes5.dex */
@f(c = "com.ovolab.asw.consumer2.network.network.controller.CartController$createOrFetchCart$getCartResponse$1", f = "CartController.kt", l = {1585}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
final class CartController$createOrFetchCart$getCartResponse$1 extends m implements l<Continuation<? super y<Cart>>, Object> {
    final /* synthetic */ FieldsRequested $fields;
    final /* synthetic */ String $guid;
    final /* synthetic */ Boolean $stocks;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ CartController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CartController$createOrFetchCart$getCartResponse$1(CartController cartController, String str, String str2, Boolean bool, FieldsRequested fieldsRequested, Continuation<? super CartController$createOrFetchCart$getCartResponse$1> continuation) {
        super(1, continuation);
        this.this$0 = cartController;
        this.$userId = str;
        this.$guid = str2;
        this.$stocks = bool;
        this.$fields = fieldsRequested;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation<j0> create(Continuation<?> continuation) {
        return new CartController$createOrFetchCart$getCartResponse$1(this.this$0, this.$userId, this.$guid, this.$stocks, this.$fields, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = b.f();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return obj;
        }
        v.b(obj);
        CartService cartService = this.this$0.service;
        String str = this.$userId;
        String str2 = this.$guid;
        Boolean bool = this.$stocks;
        FieldsRequested fieldsRequested = this.$fields;
        this.label = 1;
        Object cart = cartService.getCart(str, str2, bool, fieldsRequested, this);
        return cart == objF ? objF : cart;
    }

    @Override // z30.l
    public final Object invoke(Continuation<? super y<Cart>> continuation) {
        return ((CartController$createOrFetchCart$getCartResponse$1) create(continuation)).invokeSuspend(j0.f45804a);
    }
}
