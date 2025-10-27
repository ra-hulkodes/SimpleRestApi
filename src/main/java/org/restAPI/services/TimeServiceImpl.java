package org.restAPI.services;

import kong.unirest.HttpResponse;
import kong.unirest.Unirest;
import org.restAPI.config.TimeApiConfig;
import org.restAPI.model.TimeApiResponse;
import org.springframework.stereotype.Service;

@Service
public class TimeServiceImpl implements TimeService{
     private TimeApiConfig timeApiConfig;

     public TimeServiceImpl(TimeApiConfig timeApiConfig){
         this.timeApiConfig = timeApiConfig;
     }

    @Override
    public String getCurrentTimme(String timeZone) {
      HttpResponse<TimeApiResponse> response = Unirest.get(
              timeApiConfig.getEndpoint() + timeApiConfig.getContinent() +"/"+ timeZone)
                .asObject(TimeApiResponse.class);
        return response.getBody().getUtc_datetime();
    }
}
