package vip.xiaonuo.dev.api;

public interface WebPushApi {
    void  addSubscription(String endpoint,String p256dh,String auth);
    void  deleteSubscription();
}
