FROM php:8.2
RUN docker-php-ext-install mysqli
WORKDIR /var/www/html
COPY php/ .

CMD ["php", "-S", "0.0.0.0:80"]