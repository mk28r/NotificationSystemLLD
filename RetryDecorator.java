class RetryDecorator implements NotificationGateway{
    private final NotificationGateway wrappedGateway ; 
    private final int maxRetry; 
    private final  int retryDelayMillis; 
    
    public RetryDecorator(NotificationGateway wrappedGateway , int maxRetry, int retryDelayMillis){
        this.wrappedGateway = wrappedGateway ; 
        this.maxRetry = maxRetry ; 
        this.retryDelayMillis = retryDelayMillis ; 
    }

    @Override 
    public void send(Notification notification) throws Exception{
        for(int attempt =0 ;attempt < maxRetry; ){

            try {
                wrappedGateway.send(notification);
                return;
            } catch (Exception e) {
                System.out.println("Error Attempt"+attempt +"failed for notifcation"+ notification.getId()+"...retrying...");
                 System.out.println("Error: Attempt " + attempt + " failed for notification " + notification.getId() + ". Retrying...");
                if (attempt >= maxRetry) {
                    System.out.println(e.getMessage());
                    throw new Exception("Failed to send notification after " + maxRetry + " attempts.", e);
                }
                Thread.sleep(retryDelayMillis);
                attempt++;
            }
            
        }
    }
}