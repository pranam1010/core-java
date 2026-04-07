class YouTubeUser {

    private int channelId;
    private String name;
    private String channelName;
    private String email;
    private int subscribers;
    private int totalVideos;
    private String category;

    public void setChannelId(int channelId){
        this.channelId = channelId;
    }

    public int getChannelId(){
        return this.channelId;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setChannelName(String channelName){
        this.channelName = channelName;
    }

    public String getChannelName(){
        return this.channelName;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return this.email;
    }

    public void setSubscribers(int subscribers){
        this.subscribers = subscribers;
    }

    public int getSubscribers(){
        return this.subscribers;
    }

    public void setTotalVideos(int totalVideos){
        this.totalVideos = totalVideos;
    }

    public int getTotalVideos(){
        return this.totalVideos;
    }

    public void setCategory(String category){
        this.category = category;
    }

    public String getCategory(){
        return this.category;
    }
}