package com.verification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializer;

@Configuration
public class GsonConfiguration
{
    @Bean
    public Gson gson()
    {
	return new GsonBuilder().registerTypeAdapter(LocalDate.class,
						     (JsonSerializer<LocalDate>) (localDate,
										  type,
										  context) -> new JsonPrimitive(localDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))))
				.registerTypeAdapter(LocalDate.class,
						     (JsonDeserializer<LocalDate>) (jsonElement,
										    type,
										    context) ->
						     {
							 JsonArray localDateArray = jsonElement.getAsJsonArray();
							 return LocalDate.of(localDateArray.get(0)
											   .getAsInt(),
									     localDateArray.get(1)
											   .getAsInt(),
									     localDateArray.get(2)
											   .getAsInt());
						     })
				.registerTypeAdapter(LocalDateTime.class,
						     (JsonSerializer<LocalDateTime>) (localDateTime,
										      type,
										      context) -> new JsonPrimitive(localDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"))))
				.registerTypeAdapter(LocalDateTime.class,
						     (JsonDeserializer<LocalDateTime>) (jsonElement,
											type,
											context) ->
						     {
							 JsonArray localDateTimeArray = jsonElement.getAsJsonArray();
							 return LocalDateTime.of(localDateTimeArray.get(0)
												   .getAsInt(),
										 localDateTimeArray.get(1)
												   .getAsInt(),
										 localDateTimeArray.get(2)
												   .getAsInt(),
										 localDateTimeArray.get(3)
												   .getAsInt(),
										 localDateTimeArray.get(4)
												   .getAsInt(),
										 localDateTimeArray.get(5)
												   .getAsInt(),
										 localDateTimeArray.get(6)
												   .getAsInt());
						     })
				.create();
    }
}